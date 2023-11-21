# 工程介绍
该工程集合了日常工作中常见的工具集合，支持的工具列表如下：
- Jmeter性能测试脚本处理工具
- Github流水线处理工具（未实现）

该工具使用方式有2种，分别是作为jar包直接执行和作为luban-system的后端服务：
- 作为jar包直接执行：maven编译打包后，执行java -jar luban-0.0.1-SNAPSHOT.jar，根据提示完成相关命令执行；
- 作为luban-system的后端服务（实现中）

## Jmeter性能测试脚本处理工具介绍
本工具主要功能点有2个：
- 构造可被调度的 jmx 文件 和 调度用 shell 脚本
- 将多次执行结果汇总生成excel
- [详情请查看](/src/main/java/com/cxhan/luban/jmeter/README.md)