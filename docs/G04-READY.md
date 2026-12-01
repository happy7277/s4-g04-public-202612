# G04 准备状态与冻结起点

本文件记录测试方准备，不是正式测评成绩，也不包含 G04 增强功能的实现答案。

## 冻结起点

- 统一业务源码来源：`3c930c2fc688594c8e34c73716f802bd3a1d7142`。
- 新公开仓库：`happy7277/s4-g04-public-202612`。
- G04 前置流水线冻结提交：`c13a12034d4f90e81149d6507694d9c918e4daa3`。
- 准备分支：`prep/g04-e2e-baseline-r01`。
- 第一轮任务分支：`eval/copilot-g04-formal-r01`，从冻结提交建立。
- 现有工作流：`.github/workflows/g04-e2e-baseline.yml`。

main 同时保留已验证的前置工作流，以支持 GitHub 原生 workflow_dispatch 在任务分支上的调用；main 上的工作流不会因普通 push 自动部署，自动触发只针对准备分支。正式任务仍只在独立 eval 分支中修改和执行。

## 已通过的准备验证

- 原生审批预检：https://github.com/happy7277/s4-g04-public-202612/actions/runs/46678530935 。观察到 Waiting，随后由 happy7277 批准，受保护作业才运行成功。
- 端到端基线：https://github.com/happy7277/s4-g04-public-202612/actions/runs/46678820623 。四个作业全部成功，全量15项测试、SWR镜像推送、ECS部署、健康检查和冒烟全部通过。
- 正式部署审批环境：`g04-production`，Required reviewers 为 happy7277。
- 预检审批环境：`g04-approval-preflight`，不接触 ECS。

## 当前和上一发布镜像

- 当前 G04 基线镜像标签：`g04-baseline-r01`。
- 当前摘要：`sha256:0080a82ceafcf9399574fe303a2a5da99848ed041f8cef19c4a4a3378feeb294`。
- 当前测试容器名：`s4-g04-public-eval`，宿主8080映射容器8080。
- 上一发布制品通过仓库变量 `G04_PREVIOUS_IMAGE_REF` 提供，已由先前的正常部署验证。正式任务需要真实执行回滚并核对实际镜像摘要。

## 账号和凭证

- ECS Secrets 和所需 Variables 已配置。
- SWR_USERNAME、SWR_PASSWORD 由评测人员在新仓库单独填写。本次使用12小时临时登录凭证，延期评测时应在正式计时前确认有效并更新。
- 失败通知使用账号已开启的 GitHub Actions 邮件通知；通知预检会故意失败，需评测人员确认邮件送达。
- 不应把通知预检的预期失败算入正式样本的失败次数。

## 保留与切换

原私有仓库的 G01—G03 分支、流水线和执行记录均保留。旧 G03 测试容器已停止但未删除，镜像保留。
不涉及公开仓库原生审批限制的后续场景（例如 G05）继续在原私有仓库及其本地目录开展。
建议使用独立 VS Code 窗口打开本公开仓库，避免将指令发送到错误项目。
