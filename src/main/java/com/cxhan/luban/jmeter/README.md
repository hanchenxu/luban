# Jmeter性能测试脚本处理工具介绍
本工具主要功能点有2个：
- 构造可被调度的 jmx 文件 和 调度用 shell 脚本
- 将多次执行结果汇总生成excel

# 构造可被调度的 jmx 文件 和 调度用 shell 脚本
- 输入：jmx文件地址 和 runConfig.properties配置文件地址
- 输出：按jmx文件名称+时间戳的文件夹、可被调度的jmx文件（jmt_test.jmx）和调度用shell脚本（auto_run_jmeter.sh）
- 使用：执行调度用shell脚本（auto_run_jmeter.sh）即可开始按runConfig.properties配置文件设定策略开始执行性能测试

# 将多次执行结果汇总生成excel
- 输入：jmeter执行结果所在文件夹、需要导出的excel文件名称
- 输出：在jmeter执行结果所在文件夹中生成指定文件名的excel文件
- 使用：在生成的excel中汇总了每次的性能测试数据，可直接使用制作图表