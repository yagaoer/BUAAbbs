# BUAAbbs

本地环境：jdk-1.8 maven-3.9.9 mysql-8.0.37
环境供参考，能跑起来项目为准

配好环境之后，修改`application.yml`文件，找到以下内容并修改
```
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/buaabbs # 修改成本地数据库
    username: root # 用户名
    password: password # 密码
    driver-class-name: com.mysql.jdbc.Driver
```

运行`BUAAbbsApplication.java`，有且仅有以下内容说明项目运行成功
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::               (v2.6.13)

2024-10-13 12:35:47.049  INFO 2684 --- [           main] com.bbs.BUAAbbsApplication               : Starting BUAAbbsApplication using Java 1.8.0_381 on yagaoyiu with PID 2684 (D:\yagao\RoadHelper\BUAAbbs\target\classes started by yagao in D:\yagao\RoadHelper\BUAAbbs)
2024-10-13 12:35:47.052  INFO 2684 --- [           main] com.bbs.BUAAbbsApplication               : No active profile set, falling back to 1 default profile: "default"
2024-10-13 12:35:48.713  INFO 2684 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port(s): 8082 (http)
2024-10-13 12:35:48.726  INFO 2684 --- [           main] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
2024-10-13 12:35:48.726  INFO 2684 --- [           main] org.apache.catalina.core.StandardEngine  : Starting Servlet engine: [Apache Tomcat/9.0.68]
2024-10-13 12:35:48.912  INFO 2684 --- [           main] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring embedded WebApplicationContext
2024-10-13 12:35:48.912  INFO 2684 --- [           main] w.s.c.ServletWebServerApplicationContext : Root WebApplicationContext: initialization completed in 1819 ms
Loading class `com.mysql.jdbc.Driver'. This is deprecated. The new driver class is `com.mysql.cj.jdbc.Driver'. The driver is automatically registered via the SPI and manual loading of the driver class is generally unnecessary.
2024-10-13 12:35:49.566  INFO 2684 --- [           main] o.s.b.a.w.s.WelcomePageHandlerMapping    : Adding welcome page: class path resource [static/index.html]
2024-10-13 12:35:49.624  WARN 2684 --- [           main] ion$DefaultTemplateResolverConfiguration : Cannot find template location: classpath:/templates/ (please add some templates, check your Thymeleaf configuration, or set spring.thymeleaf.check-template-location=false)
2024-10-13 12:35:49.709  INFO 2684 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 8082 (http) with context path ''
2024-10-13 12:35:49.717  INFO 2684 --- [           main] com.bbs.BUAAbbsApplication               : Started BUAAbbsApplication in 3.122 seconds (JVM running for 3.68)
```

找到`create_table(updating).sql`文件，执行建表语句本地建表
找到`实体说明(更新中).md`查看字段意义

本地请求前缀：http://localhost:8082

前端直接请求或者通过Apifox请求均可，Apifox中保存了接口信息以及请求样例

