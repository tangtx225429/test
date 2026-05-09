# 高校选课管理系统 - 简易实现

运行：

```bash
mvn spring-boot:run
```

访问 http://localhost:8080/ 打开页面，粘贴 CSV（每行 studentId,courseId,courseName[,courseType]），点击导入。

示例 CSV：

```
S000001,C000001,Java程序设计,专业课
S000002,C000003,计算机网络,公共课
S000001,C000001,Java程序设计,专业课
```
