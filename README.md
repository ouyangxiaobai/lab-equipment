# 高校实验室管理系统 · 设备从借出到归还

[99源码网项目介绍](https://ym.maptoface.com/archives/59041) · Spring Boot 2.2.2 / Vue / MySQL

管理员维护供应商、设备分类与设备信息，登记购置、调拨、维修和退库。跟读代码时可以先沿着一台设备的借用、续借、归还记录查下去。

## 本地准备

1. 在隔离环境准备 JDK 8、Maven、MySQL 和 Node.js。新建空数据库 gxsysgl，选择该库后用 MySQL 客户端执行 source schema.sql。脚本只含 15 张表的结构，未包含原始用户、令牌或业务记录。
2. 为本地测试单独设置管理员。在本地客户端将下方占位符替换成一次性演示口令，切勿复用真实密码。
   
   INSERT INTO users(username,password) VALUES ('lab_demo','替换为本地口令');

3. 设置环境变量 DB_USER 与 DB_PASSWORD，使用仅能访问测试库的本地账户。在根目录运行 mvn spring-boot:run。后端地址为 http://localhost:8080/springbooti8s88/ 。
4. 另开终端进入 admin，运行 npm ci --legacy-peer-deps 和 npm run serve，访问 http://localhost:8081/ 。如接口返回 404，对照 admin/src/utils/base.js、vue.config.js 和 application.yml 检查路径前缀。旧版依赖和账号存储方式只适合隔离学习，勿直接对公网开放。

## 运行截图与验证方法

使用 Node 20 时，旧版 Webpack 需要兼容选项。仅在本地构建终端中执行 PowerShell 命令 $env:NODE_OPTIONS="--openssl-legacy-provider"，再运行 npm run build。当前版本用 Dart Sass 替代 node-sass，并将旧的 /deep/ 选择器迁移到 ::v-deep。

![登录页](docs/login.png)

在空库导入 schema.sql 后，再执行一次 demo.sql，使用自建的 lab_demo 管理员登录。设备分类中应该看到电子测量、光学仪器和环境监测。

![三种设备分类](docs/shebeifenlei.png)

切换到设备信息，页面会弹出数量预警。列表配置的 remindend 是 10，控制器用 le 比较，数量等于 10 也算。模拟库有三类设备，余量依次是 5、4、8，均在预警范围内。

![数量提醒](docs/warning.png)

关闭提示后按设备编号定位 LAB-001，记录示波器初始数量。进价和数量均为模拟数据。

![设备台账](docs/shebeixinxi.png)

首次进入借用页时应该是空表。这个基线能帮助区分已有记录和本次新增记录。

![尚未借用的初始状态](docs/shebeijieyong.png)

## 读懂借用流程

| 要核对的内容 | 数据表 | 检查方法 |
| --- | --- | --- |
| 设备余量 | shebeixinxi | 提交前后刷新数量 |
| 借用记录 | shebeijieyong | 对照数量、借用日期与天数 |
| 延期和归还 | shebeixujie、shebeiguihai | 分别检查记录，避免把续借算作第二次借出 |

## 借出两台后，为什么要同时看两张表？

用模拟设备设置初始数量 5，借出 2 台。期望余量为 3，借用列表增加一笔数量为 2 的单据。如果只看到余量变化，还不能认定借用成功。

在 admin/src/views/modules/shebeijieyong/add-or-update.vue 搜索 crossTable。页面先计算剩余数量，若小于零会提示数量不足。接下来它发出更新请求，随后才校验借用表单。校验通过时，新单据才交给 ShebeijieyongController 的 save 方法写入。

建议用独立测试库对比完整表单和漏填必填项两种情况。后者应保持余量 5 且没有新单。当前代码存在先扣减后校验的风险。改造时可将校验、条件扣减和插入单据放在同一服务端事务内，写入失败时回滚。

测试使用 MySQL 5.7 和本地模拟数据，已完成后端打包、前端生产构建、管理员登录和三个列表页面的检查。测试将前端构建文件与本地接口同源加载，未验证开发代理及实际借还写入。自有代码遵循 MIT，第三方组件保留原许可与署名。
