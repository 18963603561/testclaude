# test - 构建后运行测试

## 描述
构建项目并运行所有测试用例，验证代码质量和功能正确性。

## 使用场景
- 代码修改后，需要验证构建和测试是否通过
- 提交代码前，确保所有单元测试都通过
- 生成测试覆盖率报告

## 执行步骤
1. 清理项目（clean）- 删除之前的构建输出
2. 编译代码（compile）- 检查代码语法和依赖
3. 运行单元测试 - 执行所有测试用例
4. 生成测试报告 - 输出测试结果和覆盖率

## 命令用法

### Maven 项目
```bash
mvn clean compile test
```

### Gradle 项目
```bash
gradle clean build test
```

## 常用选项

### 只运行特定的测试类
```bash
# Maven
mvn test -Dtest=UserServiceTest

# Gradle
gradle test --tests UserServiceTest
```

### 跳过测试，只编译
```bash
# Maven
mvn clean compile -DskipTests

# Gradle
gradle clean build -x test
```

### 生成测试覆盖率报告
```bash
# Maven (需要配置 JaCoCo 插件)
mvn clean test jacoco:report

# Gradle (需要配置 JaCoCo 插件)
gradle test jacocoTestReport
```

### 显示详细的测试输出
```bash
# Maven
mvn test -X

# Gradle
gradle test --info
```

## 常见问题

### Q: 测试用例执行失败怎么办？
A: 检查失败信息，定位到具体的测试类和方法，然后：
1. 查看测试代码和实现代码
2. 检查测试数据是否正确
3. 运行单个失败的测试进行调试
4. 查看日志输出获取更多信息

### Q: 如何加速测试执行？
A:
- 使用 Maven 并行执行：`mvn test -T 1C`
- 使用 Gradle 并行执行：`gradle test --parallel`
- 跳过集成测试，只运行单元测试

### Q: 测试覆盖率不达标怎么办？
A:
1. 运行覆盖率报告：`mvn clean test jacoco:report`
2. 打开 `target/site/jacoco/index.html` 查看覆盖率详情
3. 为未覆盖的代码添加测试用例
4. 目标是达到 80% 以上的覆盖率

## 测试输出示例

```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.service.UserServiceTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.234 s
[INFO] Running com.example.controller.UserControllerTest
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.456 s
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 156, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] BUILD SUCCESS
[INFO] Total time: 12.567 s
[INFO] Finished at: 2024-01-18T10:30:45+08:00
```

## 相关命令
- `build` - 完整的构建流程，包含测试
- `compile` - 仅编译代码
- `clean` - 清理构建产物

## 最佳实践
- 在提交代码前始终运行测试
- 保持测试用例的独立性，不依赖执行顺序
- 定期检查和更新测试覆盖率
- 使用有意义的测试方法名称和注释
- 及时修复失败的测试，不要忽视失败
