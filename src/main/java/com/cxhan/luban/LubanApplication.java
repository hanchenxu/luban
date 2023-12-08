package com.cxhan.luban;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.cxhan.luban")
@MapperScan("com.cxhan.luban.mapper")
public class LubanApplication {
    public static void main(String[] args) {
        // 获取运行方式
        String runType = String.valueOf(LubanApplication.class.getResource("LubanApplication.class"));
        // 以 jar 的方式运行
        if (runType != null && runType.startsWith("jar:")) {
            if (args.length > 0) {
                String toolName = args[0];
                switch (toolName) {
                    case "springboot":
                        SpringApplication.run(LubanApplication.class, args);
                        break;
                    case "jmeter":
                        runByJmeter(args);
                        break;
                    case "kafka":
                        runByKafka(args);
                        break;
                    default:
                        System.out.println("该工具 " + toolName + " 暂不支持，请检查输入。");
                        break;
                }
            } else {
                printInfo();
            }
        } else { // 从idea启动
            SpringApplication.run(LubanApplication.class, args);
            System.out.println("==========服务端启动完成==========");
        }
    }

    public static void runByJmeter(String[] args) {
        if (args.length != 4) {
            jmeterToolPrintInfo();
        } else {
            com.cxhan.luban.util.jmeter.MainRun.runByJar(args[1], args[2], args[3]);
        }
    }

    public static void runByKafka(String[] args) {
        if (args.length >= 3) {
            com.cxhan.luban.util.kafka.MainRun.runByJar(args);
        } else {
            kafkaToolPrintInfo();
        }
    }

    public static void printInfo() {
        System.out.println("通过执行java -jar luban-0.0.1-SNAPSHOT.jar [toolName] [...参数] 的方式使用工具，目前toolName的选项有：");
        System.out.println("springboot - 对应功能：作为后端服务启动（示例：java -jar luban-0.0.1-SNAPSHOT.jar springboot）");
        System.out.println("jmeter - 对应工具：Jmeter性能测试脚本处理工具（示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter）");
        System.out.println("kafka - 对应工具：Kafka消息收发工具（示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka）");
    }

    public static void jmeterToolPrintInfo() {
        System.out.println("=》=》=》=》Jmeter性能测试脚本处理工具介绍《=《=《=《=");
        System.out.println("功能1：构造可被调度的 jmx 文件 和 调度用 shell 脚本");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter test [jmxFileName] [runConfigPath]");
        System.out.println("  参数：jmeter-使用jmeter工具，test-构造脚本，jmxFileName-已生成的jmx文件名称，runConfigPath-配置文件");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter test /home/test/demo.jmx /home/test/runConfig.properties");
        System.out.println("功能2：定时执行调度用 shell 脚本");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter run [shellScriptPath] [executionTimeStr]");
        System.out.println("  参数：jmeter-使用jmeter工具，run-定时执行，shellScriptPath-shell脚本绝对路径(需要有可执行权限)，executionTimeStr-定时执行的时间点");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter run /home/test/auto_run_jmeter.sh \"2023-12-08 14:23:48\"");
        System.out.println("功能3：将多次执行结果汇总生成excel");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter report [reportFileName] [reportFilePath]");
        System.out.println("  参数：jmeter-使用jmeter工具，report-生成报告，reportFileName-要生成的报告的excel文件，reportFilePath-执行结果所在目录");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter report report.xlsx /home/test");
    }

    public static void kafkaToolPrintInfo() {
        System.out.println("=》=》=》=》Kafka消息收发工具介绍《=《=《=《=");
        System.out.println("功能1：发送消息");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka sendMessage [topic] [message]");
        System.out.println("  参数：kafka-使用kafka工具，sendMessage-发送消息，topic-topicName，message-消息体");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka sendMessage topicName 'i am message'");
        System.out.println("功能2：创建监听者");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka createConsumer [group] [topic]");
        System.out.println("  参数：kafka-使用kafka工具，createConsumer-创建监听者，group-分组信息，topic-topic");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka createConsumer group-a topic-a");
        System.out.println("功能3：移除监听者");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka removeConsumer [group]");
        System.out.println("  参数：kafka-使用kafka工具，removeConsumer-移除监听者，group-分组信息");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka removeConsumer group-a");
        System.out.println("功能4：删除Topic");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka deleteTopic [topic]");
        System.out.println("  参数：kafka-使用kafka工具，deleteTopic-删除Topic，topic-topic");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka deleteTopic topic-a");
    }
}
