---
name: commit-message-cn
description: 当用户要提交代码、写 commit message、准备 git commit 时使用。输出：变更摘要 + 3个候选 commit message + 提交前自检清单。
---

# 提交信息助手（中文）

## 启动条件
用户表达“我要提交了 / 帮我写 commit message / 生成提交说明 / git commit 怎么写”。

## 工作流程
1) 先问一句：这次提交的目标是什么（功能/修复/重构/文档）？如果用户已说明则跳过。
2) 生成 **变更摘要**（3-6 条要点，面向审阅者）
3) 生成 **3 个候选 commit message**：
   - 1 个偏规范（Conventional Commits：feat/fix/refactor/docs）
   - 1 个偏简短
   - 1 个偏详细（带 scope）
4) 输出 **提交前自检清单**（至少包含：测试、格式化、影响面、回滚方案、风险点）

## 输出格式（固定）
按如下标题输出：
### 变更摘要
- ...

### 候选 Commit Message（3 个）
1) ...
2) ...
3) ...

### 提交前自检清单
- [ ] ...
