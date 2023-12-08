package com.cxhan.luban;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class MyTestCode {
    public static void main(String[] args) {
        // 设置要执行的Shell脚本路径
        String shellScriptPath = "/Users/hancx/Desktop/jmeter/baidu-1701843767486/auto_run_jmeter.sh";

        // 设置要执行的具体时间点的字符串格式
        String executionTimeStr = "2023-12-08 14:02:00";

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
                // 可以添加更多的逻辑，例如等待脚本执行完成等
                process.waitFor();
                // 可以添加日志或其他处理逻辑
                System.out.println("Shell脚本执行成功！");
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
                // 可以添加错误处理逻辑
                System.err.println("执行Shell脚本时发生错误：" + e.getMessage());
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
