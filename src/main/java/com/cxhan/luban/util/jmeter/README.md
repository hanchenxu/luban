# Jmeter性能测试脚本处理工具介绍

本工具主要功能点有3个：

- 构造可被调度的 jmx 文件 和 调度用 shell 脚本
- 在指定时间点执行指定的shell脚本
- 将多次执行结果汇总生成excel

## 构造可被调度的 jmx 文件 和 调度用 shell 脚本

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter test [jmxFileName] [runConfigPath]
- 参数：jmeter-使用jmeter工具，test-构造脚本，jmxFileName-已生成的jmx文件名称，runConfigPath-配置文件
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter test /home/test/demo.jmx /home/test/runConfig.properties
- 输出：按jmx文件名称+时间戳的文件夹、可被调度的jmx文件（jmt_test.jmx）和调度用shell脚本（auto_run_jmeter.sh）
- 使用：执行调度用shell脚本（auto_run_jmeter.sh）即可开始按runConfig.properties配置文件设定策略开始执行性能测试

## 在指定时间点执行指定的shell脚本

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter run [shellScriptPath] [executionTimeStr]
- 参数：jmeter-使用jmeter工具，run-定时执行，shellScriptPath-shell脚本绝对路径(需要有可执行权限)，executionTimeStr-定时执行的时间点
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter run /home/test/auto_run_jmeter.sh "2023-12-08 14:23:48"
- 输出：在指定时间点执行指定的shell脚本
- 使用：在指定时间点执行指定的shell脚本

## 将多次执行结果汇总生成excel

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter report [reportFileName] [reportFilePath]
- 参数：jmeter-使用jmeter工具，report-生成报告，reportFileName-要生成的报告的excel文件，reportFilePath-执行结果所在目录
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter report report.xlsx /home/test
- 输出：在jmeter执行结果所在文件夹中生成指定文件名的excel文件
- 使用：在生成的excel中汇总了每次的性能测试数据，可直接使用制作图表