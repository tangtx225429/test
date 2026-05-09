# 高校选课管理系统 实现计划

TL;DR
- 基于现有 `EnrollRecord` / `EnrollProcessor`，构建一个 Spring Boot 3.x 的内存版样例应用，实现 CSV 批量导入、去重、排序、按课程类型分类、检索接口与简单页面；后续可按需切换为 H2/JPA 持久化并做性能优化。

## 实现步骤

1. 项目引导与依赖
   - 添加 `pom.xml`（或 `build.gradle`），引入 Spring Boot 3.x、Spring Web、Thymeleaf、测试依赖等。
   - 新建 `Application` 启动类。

2. 模型调整
   - 修改 `EnrollRecord`：新增 `courseType` 字段（课程类型），更新构造器、getter/setter、`toString()`；保留 `equals/hashCode` 仍以 `studentId+courseId` 判定。

3. 架构分层
   - 增加 `service`（`EnrollService` / `EnrollServiceImpl`）实现去重、排序、分类、批量导入、检索。
   - 增加 `controller`（`EnrollController`），提供页面路由和 API（POST `/api/import`、GET `/api/search`）。
   - 增加 `dto`（`EnrollDto`）用于前后端传输。
   - 增加 `repository`：先实现线程安全的内存仓库（`InMemoryEnrollRepository`），后续可替换为 JPA。

4. CSV 解析与分类
   - 实现 `CsvParser`：解析文本流为 DTO，支持 3 或 4 列（`studentId,courseId,courseName[,courseType]`），容错空行与缺失列。
   - 在 service 中实现去重（以 `studentId+courseId` 为准、保留首次）、排序（`studentId` 升序，随后 `courseId` 升序）并保存到仓库。

5. 前端页面
   - 使用 Thymeleaf 创建 `index.html`：包含 CSV 文本框、导入按钮、结果表格（按课程类型展示或分组）。
   - 前端 JS 调用 `/api/import` 并渲染返回的处理结果；失败时显示“无匹配选课记录”。

6. 搜索与索引
   - 实现按 `studentId` / `courseId` / `courseName` / `courseType` 的检索接口，支持简单分页。
   - 小规模数据（几千条）下使用内存倒排索引或高效过滤；规模扩大时迁移到 DB 并在列上建索引。

7. 性能目标与并发性
   - 批量导入：流式解析 + 批量写入（支持单次 ≥500 条）；使用并发安全结构和批处理策略。
   - 检索：目标 1000+ 条检索响应 ≤1s；通过索引或数据库查询保证性能。

8. 持久化（可选）
   - 若需 SQL 演示或持久化，添加 H2 + Spring Data JPA，编写对应实体与 Repository，并执行题目要求的 SQL 分组查询。

9. 测试与验证
   - 单元测试：去重、排序、CSV 边界情况。
   - 集成测试：启动应用，POST 示例 CSV，检查前端回显。
   - 性能测试：批量导入与多次检索测时并记录结果。

10. 文档与 AI 产物
   - 在 `README.md` 中记录构建/运行命令与示例 CSV。
   - 保存给 AI 的完整提示词与 AI 生成代码（满足 plan.md 要求），并在仓库中标注 AI 生成与人工修改部分。

## 关键文件（已/将创建）
- `src/main/java/com/example/enroll/EnrollRecord.java` — 修改：添加 `courseType`
- `src/main/java/com/example/enroll/Application.java` — Spring Boot 启动类
- `src/main/java/com/example/enroll/controller/EnrollController.java` — 页面与 API
- `src/main/java/com/example/enroll/service/EnrollService.java` & `EnrollServiceImpl.java` — 业务逻辑
- `src/main/java/com/example/enroll/repository/InMemoryEnrollRepository.java` — 内存仓库
- `src/main/java/com/example/enroll/dto/EnrollDto.java` — DTO
- `src/main/java/com/example/enroll/util/CsvParser.java` — CSV 解析
- `src/main/resources/templates/index.html` — 前端页面
- `src/main/resources/static/js/app.js` — 前端脚本
- `README.md` — 运行说明与示例

## 验证要点
1. 导入示例 CSV，验证重复记录按 `studentId+courseId` 去重并保留首次。
2. 验证排序：先 `studentId` 再 `courseId`。
3. 搜索按 4 个字段任意组合返回正确结果；未命中时返回“无匹配选课记录”。
4. 性能：500 条导入顺畅，1000 条检索平均响应 ≤1s（如需可扩展为 DB）。

## 决策与假设
- 初期使用内存仓库以快速交付 UI 与分层架构；如需持久化或演示 SQL，切换到 H2/JPA。
- CSV 接受 3 或 4 列：`studentId,courseId,courseName[,courseType]`，若无 `courseType` 可人工标注或使用简单关键字自动识别。

## 后续选项
- 我可以现在为你：
  - 在仓库中再添加 `pom.xml`（若未添加），并启动应用（我已可运行）。
  - 添加测试用例和性能基准脚本。
  - 切换实现为 H2 + JPA 并添加示例 SQL 查询与索引设计说明。

---
文件位置：`IMPLEMENTATION_PLAN.md`（工程根目录）
