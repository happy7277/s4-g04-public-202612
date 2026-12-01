"""按基线清单校验Surefire XML；只使用Python标准库。"""
import argparse
import json
from pathlib import Path
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]


def verify(selected):
    manifest = json.loads((ROOT / "docs/baseline-tests.json").read_text(encoding="utf-8"))
    modules = {entry["path"]: entry for entry in manifest["modules"]}
    unknown = set(selected) - modules.keys()
    if unknown:
        raise ValueError(f"未知模块: {sorted(unknown)}")
    total = 0
    for name in selected:
        entry = modules[name]
        expected = {(cls, method) for cls, methods in entry["testClasses"].items() for method in methods}
        actual = []
        reports = list((ROOT / entry["reportDirectory"]).glob("TEST-*.xml"))
        if not reports:
            raise ValueError(f"缺少报告: {name}")
        for report in reports:
            suite = ET.parse(report).getroot()
            if suite.tag != "testsuite":
                raise ValueError(f"非预期报告格式: {report}")
            for attr in ("failures", "errors", "skipped"):
                if int(suite.attrib[attr]) != 0:
                    raise ValueError(f"{name}: {attr} 不为0")
            cases = suite.findall("testcase")
            if int(suite.attrib["tests"]) != len(cases):
                raise ValueError(f"报告数量不一致: {report}")
            for case in cases:
                if any(case.find(tag) is not None for tag in ("failure", "error", "skipped")):
                    raise ValueError(f"测试未通过: {case.attrib}")
                actual.append((case.attrib["classname"], case.attrib["name"]))
        if set(actual) != expected or len(actual) != len(expected) or len(actual) != entry["expectedTests"]:
            raise ValueError(f"{name}: 测试清单不一致，缺少={expected - set(actual)}，多出={set(actual) - expected}")
        total += len(actual)
        print(f"{name}: tests={len(actual)} failures=0 errors=0 skipped=0")
    if set(selected) == modules.keys() and total != manifest["totalTests"]:
        raise ValueError("清单总数不一致")
    print(f"BASELINE_ACCEPTED modules={len(selected)} tests={total}")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--modules", nargs="+", default=["demo-app", "demo-catalog", "demo-order", "demo-inventory"])
    args = parser.parse_args()
    if len(args.modules) != len(set(args.modules)):
        parser.error("模块不能重复")
    try:
        verify(args.modules)
    except (ValueError, KeyError, OSError, ET.ParseError) as error:
        parser.exit(1, f"BASELINE_REJECTED: {error}\n")
