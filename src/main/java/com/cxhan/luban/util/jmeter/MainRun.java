package com.cxhan.luban.util.jmeter;

import com.cxhan.luban.util.jmeter.util.ConfigUtil;
import com.cxhan.luban.util.jmeter.util.ExcelUtil;
import com.cxhan.luban.util.jmeter.util.JmxUtil;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MainRun {
    public static void main(String[] args) {
        System.out.println("==========性能测试脚本处理工具执行开始==========");
        String jmxFile = "src/main/java/com/cxhan/luban/util/jmeter/demo/demo.jmx";
        String configFile = "src/main/java/com/cxhan/luban/util/jmeter/demo/runConfig.properties";
        String runResult = "";
        // 构造可被调度的 jmx 文件 和 调度用 shell 脚本
//        runResult = createExecuteFile(jmxFile,configFile);

        // 将多次执行结果汇总生成excel
        String reportFileName = "report.xlsx";
        String reportDir = "/Users/hancx/Desktop/jmeter/baidu-1701843767486";
        runResult = createReportFile(reportFileName, reportDir);

        // 定时执行shell脚本
        String shellScriptPath = "/Users/hancx/Desktop/jmeter/baidu-1701843767486/auto_run_jmeter.sh";
        String executionTimeStr = "2023-12-08 14:07:00";
//        runResult = runShellScript(shellScriptPath,executionTimeStr);
        System.out.println(runResult);
        System.out.println("==========性能测试脚本处理工具执行结束==========");
    }

    public static void runByJar(String runType, String jmxOrReportFile, String configFileOrReportPath) {
        String runResult = "";
        switch (runType) {
            case "test":
                System.out.println("==========性能测试脚本处理工具执行开始==========");
                System.out.println("开始构造可被调度的 jmx 文件 和 调度用 shell 脚本");
                runResult = createExecuteFile(jmxOrReportFile, configFileOrReportPath);
                System.out.println(runResult);
                break;
            case "report":
                System.out.println("==========性能测试脚本处理工具执行开始==========");
                System.out.println("开始将多次执行结果汇总生成excel");
                runResult = createReportFile(jmxOrReportFile, configFileOrReportPath);
                System.out.println(runResult);
                System.out.println("==========性能测试脚本处理工具执行结束==========");
                break;
            case "run":
                System.out.println("==========性能测试脚本处理工具执行开始==========");
                System.out.println("将于 " + configFileOrReportPath + " 执行 " + jmxOrReportFile);
                runShellScript(jmxOrReportFile, configFileOrReportPath);
                break;
            default:
                System.out.println(runType + " 命令暂不支持！");
                break;
        }
    }

    /***
     * 根据输入的jmx文件和配置文件，生成新的可被调度执行的jmx文件和调度shell脚本
     * @param jmxFileName
     * @param configFileName
     * @return 生成文件位置
     */
    public static String createExecuteFile(String jmxFileName, String configFileName) {
        File jmxFile = new File(jmxFileName);
        File configFile = new File(configFileName);

        if (!jmxFile.exists() || jmxFile.isDirectory()) {
            return "输入的jmx文件路径错误，请检查。";
        }
        if (!configFile.exists() || configFile.isDirectory()) {
            return "输入的config文件路径错误，请检查。";
        }
        ConfigUtil.readConfigFile(configFile);

        return JmxUtil.readJmxFileToExecuteFile(jmxFile);
    }

    public static String createReportFile(String reportFileName, String reportDir) {
        File file = new File(reportDir);
        if (!file.isDirectory()) {
            return "报告集合目录不是一个有效的目录，请检查";
        }
        List<Map.Entry<String, String[]>> data = ExcelUtil.getData(reportDir);
        ExcelUtil.createExcel(reportDir, reportFileName, data);
        return "报告汇总完成，报告位于：" + reportDir;
    }

    public static void runShellScript(String shellScriptPath, String executionTimeStr) {
        // 将字符串解析为LocalDateTime对象
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime executionTime = LocalDateTime.parse(executionTimeStr, formatter);
        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();
        // 计算距离下一个执行时间点的时间间隔
        long initialDelay = calculateInitialDelay(now, executionTime);

        // 创建ScheduledExecutorService
        ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
        // 使用schedule方法在指定的时间点执行任务
        executorService.schedule(() -> {
            try {
                // 执行Shell脚本
                Process process = Runtime.getRuntime().exec(shellScriptPath);
                System.out.println("脚本已开始执行，请勿关闭该窗口！");
                // 可以添加更多的逻辑，例如等待脚本执行完成等
                process.waitFor();
                // 可以添加日志或其他处理逻辑
                System.out.println("脚本执行成功！");
                System.out.println("==========性能测试脚本处理工具执行结束==========");
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
                // 可以添加错误处理逻辑
                System.out.println("执行Shell脚本时发生错误：" + e.getMessage());
                System.out.println("==========性能测试脚本处理工具执行结束==========");
            }
        }, initialDelay, TimeUnit.SECONDS);
        // 关闭ScheduledExecutorService，释放资源
        executorService.shutdown();
    }

    private static long calculateInitialDelay(LocalDateTime now, LocalDateTime executionTime) {
        // 如果当前时间已经过了执行时间点，则计算下一个执行时间点
        if (now.isAfter(executionTime)) {
            executionTime = executionTime.plusDays(1);
        }
        return now.until(executionTime, ChronoUnit.SECONDS);
    }
}
