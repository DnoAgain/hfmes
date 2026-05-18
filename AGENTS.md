# AGENTS.md — hfmes

## 项目概览
- **类型**：Eclipse Dynamic Web Project（非 Maven/Gradle）
- **系统**：厦门宏发 MES（制造执行系统），Spring MVC + Hibernate 传统 Java Web 应用
- **入口**：`hfmes/WebContent/WEB-INF/web.xml` → 多 DispatcherServlet

## 技术栈（关键版本）
| 组件 | 版本 | 说明 |
|------|------|------|
| JDK | Zulu 8.90.0.19 (Java 8) | `.classpath` 硬编码 |
| Tomcat | 9.0 | Servlet 3.1 / JSP |
| Spring Framework | 5.2.0.RELEASE | MVC + ORM + TX + AOP |
| Hibernate ORM | 5.4.6.Final | 注解映射 + 二级缓存 |
| Hibernate Search | 5.11.3.Final | Lucene 全文检索 |
| Hibernate Validator | 6.1.2.Final | Bean Validation |
| PostgreSQL JDBC | 42.2.5 | 主数据库 |
| Druid | 1.0.1 | 连接池 |
| Apache POI | 5.2.3 | Excel 导入/导出 |
| iText | 5.5.4 | PDF 导出 |
| Apache Axis2 | 1.7.9 | SAP WebService 集成 |
| Ehcache | 2.6.6 | Hibernate 二级缓存 |
| Logback | 1.1.2 | 日志（硬编码 Windows 路径） |
| 前端 | jQuery + jqGrid + Bootstrap/ACE Admin | JSP 页面 |

依赖库目录：`/Users/warmcx/Project/weblib52`（217 个 JAR，Eclipse User Library）

## 目录结构
```
hfmes/
├── src/java/com/proiot/        # Java 源码（Controller/Service/DAO/Domain）
├── src/resources/             # 配置源文件（Spring, properties, i18n, logback）
├── WebContent/
│   ├── pages/                 # JSP 视图页面
│   ├── plugins/               # jQuery/jqGrid/ACE 等前端库
│   └── WEB-INF/
│       ├── classes/           # 编译输出 + 资源文件副本（与 src/resources 双份）
│       ├── lib/               # 运行时库
│       └── web.xml            # Web 入口配置
```

## 多 Servlet URL 映射
| Servlet | 后缀 | 用途 |
|---------|------|------|
| `springmvc` | `*.ef`, `*.ad` | 主 Web 页面（PC / 移动端免登录） |
| `tvdemo` | `*.tv` | TV 看板 |
| `caddemo` | `*.m` | CAD 下载 |
| `mes` | `/api/mes/*` | REST API（MES 接口） |

Spring 配置文件：
- `applicationContext.xml`：全局 Bean、数据源、事务、Hibernate SessionFactory、SAP WebService
- `springmvc-servlet.xml` / `mes-servlet.xml`：Controller 扫描、MVC 配置（内容几乎相同）

## 分层架构约定
```
Controller (com.proiot.*.controller)
    ↓ @Autowired
ServiceImpl (com.proiot.*.service.impl) — @Service，继承接口
    ↓ @Autowired
DAO (com.proiot.*.dao) — 使用 HibernateTemplate / HibernateDaoSupport
    ↓
Domain (com.proiot.*.domain) — JPA 注解 + 继承 BaseObject<T>
```

**BaseObject 公共字段**：`id`, `version`, `createBy`, `createDatetime`, `updateBy`, `updateDatetime`
- 乐观锁：`version` 自动递增，编辑提交时必须携带原 version
- 序列生成器：`{table_name}_id_seq`
- 自定义物理命名策略：`ProiotImprovedImplicit`（驼峰 → 下划线）

## Controller 开发模式
新增功能时请复用以下 URL 约定：
- **列表页**：`/{module}/*List.ef` → `ModelAndView("模块/页面名")`
- **数据查询**：`/ajaxSearch*List.ef` → 返回 `PaginationSupport` (JSON，jqGrid 消费)
- **新增/编辑**：`/ajaxUpdate*.ef`（jqGrid inline edit）, `/ajaxSave*Detail.ef`（form 提交，带 `@Valid` 校验）
- **删除**：`/ajaxDelete*.ef` → 返回 JSON Result
- **导出 Excel**：`/export*ListToExcel.ef` → 自定义 `*ListExcelView`（Spring View）
- **导出 PDF**：`/export*ListToPDF.ef` → 自定义 `*ListItext5PDFView`
- **Excel 上传**：`/ajaxUpload*List.ef` → `MultipartFile[]`

## 关键配置与陷阱

### 1. 资源文件双份存在
`src/resources/` 与 `WebContent/WEB-INF/classes/` 内容相同。修改配置后**两处都要同步**，否则 Eclipse 自动编译可能只同步一处。

### 2. logback.xml 硬编码 Windows 路径
`src/resources/logback.xml` 中日志路径写死为 `d:/temp/logs/ckpcs/...`，在非 Windows 环境运行会失败。需要时修改或注释掉 `FILE` / `DAYROLLERFILE` / `CONTROLLFILE` / `MESDAYROLLERFILE` / `exportToGYFile` 等 appender 的文件路径。

### 3. .gitignore 损坏
`.gitignore` 是 RTF 格式文件（非标准文本），Git 无法正确解析。如需忽略，应重写为纯文本格式。

### 4. 外部 JAR 绝对路径
`.classpath` 中引用 `/Users/warmcx/Project/NetDeviceSDKP2_V2_2_7.jar`（网络设备 SDK）。如在其他机器导入，需修正路径或复制 JAR 到项目内。

### 5. 无构建脚本
本项目没有 Maven/Gradle，也没有 CI 配置。编译部署依赖 Eclipse "Build Project" → Export WAR → 部署到 Tomcat。

### 6. 数据库
直接连接现有 PostgreSQL 开发数据库（`application.properties` 配置）。
- JDBC URL：`jdbc:postgresql://127.0.0.1:5432/xmhf`
- 用户/密码见 `application.properties`

### 7. SAP/MES 集成
`applicationContext.xml` 中配置 `XMHFWebservice` Bean，通过 Axis2 调用 SAP REST 接口（WBS、工单、质量反馈等）。环境切换需手动修改 `application.properties` 中的 URL。

## i18n 资源文件
- `i18n/system_zh_CN.properties` — 系统常量
- `i18n/error_message_zh_CN.properties` — 错误信息（校验消息需加前缀，如 `productError.code.NotNull`）
- `i18n/label_caption_zh_CN.properties` — 页面标签
- `i18n/sys_error_zh_CN.properties` — 系统错误
- `i18n/sys_menu_caption_zh_CN.properties` — 菜单标题

## 事务配置
`applicationContext.xml` 中 AOP 事务拦截：
- `com.proiot.*.service..*` 所有方法
- 方法名前缀匹配：`add*`, `update*`, `delete*`, `increase*`, `drop*`, `confirm*`, `cancel*`, `change*`, `login*`, `regiseter*`
- **读取方法默认无事务**，如有需要显式配置

## 输出语言
- 代码注释/文档：中文
- 代码中硬编码字符串：中文
