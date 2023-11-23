package com.cxhan.luban;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static com.cxhan.luban.util.jmeter.MainRun.runByJar;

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
            runByJar(args[1], args[2], args[3]);
        }
    }

    public static void printInfo() {
        System.out.println("通过执行java -jar luban-0.0.1-SNAPSHOT.jar [toolName] [...参数] 的方式使用工具，目前toolName的选项有：");
        System.out.println("springboot - 对应功能：作为后端服务启动（示例：java -jar luban-0.0.1-SNAPSHOT.jar springboot）");
        System.out.println("jmeter - 对应工具：Jmeter性能测试脚本处理工具（示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter）");
    }

    public static void jmeterToolPrintInfo() {
        System.out.println("=》=》=》=》Jmeter性能测试脚本处理工具介绍《=《=《=《=");
        System.out.println("功能1：构造可被调度的 jmx 文件 和 调度用 shell 脚本");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter test [jmxFileName] [runConfigPath]");
        System.out.println("  参数：jmeter-使用jmeter工具，test-构造脚本，jmxFileName-已生成的jmx文件名称，runConfigPath-配置文件");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter test /home/test/demo.jmx /home/test/jmeterRunConfig.properties");
        System.out.println("功能2：将多次执行结果汇总生成excel");
        System.out.println("  命令：java -jar luban-0.0.1-SNAPSHOT.jar jmeter report [reportFileName] [reportFilePath]");
        System.out.println("  参数：jmeter-使用jmeter工具，report-生成报告，reportFileName-要生成的报告的excel文件，reportFilePath-执行结果所在目录");
        System.out.println("  示例：java -jar luban-0.0.1-SNAPSHOT.jar jmeter report report.xlsx /home/test");
    }
}
