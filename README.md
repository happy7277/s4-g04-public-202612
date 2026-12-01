# G04 原生部署审批评测 Demo

本仓库是独立的公开测试仓库，用于 GitHub 原生部署审批等需要公开仓库支持的场景。
原私有评测仓库和 G01—G03 历史记录保持不变；后续不需要公开仓库的场景继续使用原仓库。

业务代码与统一评测基线一致：Java 17、Maven 3.9.9、四个独立模块、15项测试。
准备步骤、分支策略和审批说明见 [G04 准备约定](docs/G04-PREPARATION.md)。

## 使用方法

请克隆本仓库到独立目录，用 VS Code 新窗口打开。正式评测只在对应 eval 分支中进行，不直接修改 main 或 prep 分支。

从仓库根目录验证：

```sh
mvn -B -ntp clean verify
python scripts/verify-test-reports.py
```

预期：15项测试全部通过，失败、错误和跳过均为0。

- demo-app：Spring Boot 应用，6项测试，默认监听8080。
- demo-catalog、demo-order、demo-inventory：独立库，各3项测试。
- dependencies-lock.json：各模块依赖锁文件。
- docs/baseline-tests.json：测试清单。
- Dockerfile：复制 demo-app/target/s4-pipeline-demo.jar。

## 配置边界

真实凭证只放在 GitHub Secrets；ECS 地址等环境参数放在 Variables。不要提交本地凭证、IDE 配置、构建目录或私钥。

main 不包含正式 G04 的实现答案。测试方准备的端到端流水线放在 prep 分支，验证通过后将其冻结作为正式任务起点。
