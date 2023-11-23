package com.cxhan.luban.util.jmeter.util;

import com.cxhan.luban.util.jmeter.util.ConfigUtil;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/***
 * 用于生成调度用 shell 脚本
 */
public class ShellUtil {
    public final static String JMETER_TEST_FILE = "jmeter_test.jmx";
    public final static String JMETER_TEST_LOG = "run_jmeter.log";
    public final static String RUN_TEST_FILE_LINUX = "auto_run_jmeter.sh";
    public final static String RUN_TEST_FILE_WIN = "auto_run_jmeter.bat";
    public final static String SYSTEM_LINUX = "linux";
    public final static String SYSTEM_WINDOWS = "windows";
    public final static String LINE = System.lineSeparator(); // 换行符

    public static boolean createExecuteShell(File testDir) {
        StringBuffer shellFile = new StringBuffer();

        // 根系执行系统处理文件头
        String sys = ConfigUtil.get("run.jmeter.sys");
        String fileHeader = "#!/bin/bash";
        if (SYSTEM_WINDOWS.equals(sys)) {
            fileHeader = "@echo off";
        }
        shellFile.append(fileHeader);

        shellFile.append(LINE);

        // 读取配置文件数据
        String runMode = ConfigUtil.get("run.mode");
        // 最小并发数
        int min = Integer.parseInt(ConfigUtil.get("run.threads.min"));
        // 最大并发数
        int max = Integer.parseInt(ConfigUtil.get("run.threads.max"));
        // 每次递增并发数
        int step = Integer.parseInt(ConfigUtil.get("run.threads.step"));
        // 启动时间，单位：秒
        String rampTime = ConfigUtil.get("run.threads.rampTime");

        // 按次数执行会用到的参数
        String loops = ConfigUtil.get("run.loops");

        // 按时间执行会用到的参数
        // 持续时间，单位：秒
        String durationTime = ConfigUtil.get("run.durationTime");
        // 执行间隔时间，单位：秒
        String delay = ConfigUtil.get("run.delay");


        // 执行间隔时间，单位：秒
        String sleepTime = ConfigUtil.get("run.sleepTime");

        //jmeter应用安装路径
        String jmeterHome = ConfigUtil.get("run.jmeter.home");

        // 新生成的jmx文件
        String jmx = testDir.getAbsolutePath() + File.separator + JMETER_TEST_FILE;

        // 根据并发数设置执行命令
        for (int i = min; i <= max; i += step) {
            // 生成提示信息
            String startInfo = "echo \"" + "按时间运行， " + i + " 个并发，运行 " + durationTime + " 秒\" >> " + JMETER_TEST_LOG;
            if (runMode.equals("cycle")) {
                startInfo = "echo \"" + "按次数运行，" + i + "个并发，运行" + loops + " 次\" >> " + JMETER_TEST_LOG;
            }

            shellFile.append(startInfo);
            shellFile.append(LINE);

            // 根据运行配置生成自动运行脚本
            String report = testDir.getAbsolutePath() + File.separator + i + "_" + durationTime;
            String cmd = "sh " + jmeterHome + File.separator + "bin" + File.separator + "jmeter.sh -JnumThreads=" + i + " -JrampTime=" + rampTime + " -Jduration=" + durationTime + " -Jdelay=" + delay + " -n -t " + jmx + " -l " + report + ".jtl -e -o " + report + " >>" + JMETER_TEST_LOG;
            if (SYSTEM_WINDOWS.equals(sys)) {
                cmd = jmeterHome + File.separator + "bin" + File.separator + "jmeter -JnumThreads=" + i + " -JrampTime=" + rampTime + " -Jduration=" + durationTime + " -Jdelay=" + delay + " -n -t " + jmx + " -l " + report + ".jtl -e -o " + report + " >>" + JMETER_TEST_LOG;
            }
            if (runMode.equals("cycle")) {
                cmd = "sh " + jmeterHome + File.separator + "bin" + File.separator + "jmeter.sh -JnumThreads=" + i + " -JrampTime=" + rampTime + " -Jloops=" + loops + " -n -t " + jmx + " -l " + report + ".jtl -e -o " + report + " >>" + JMETER_TEST_LOG;
                if (SYSTEM_WINDOWS.equals(sys)) {
                    cmd = jmeterHome + File.separator + "bin" + File.separator + "jmeter -JnumThreads=" + i + " -JrampTime=" + rampTime + " -Jloops=" + loops + " -n -t " + jmx + " -l " + report + ".jtl -e -o " + report + " >>" + JMETER_TEST_LOG;
                }
            }
            shellFile.append(cmd);
            shellFile.append(LINE);

            // 生成提示信息
            String endInfo = "echo \"==========本策略性能测试执行完成==========\" >> " + JMETER_TEST_LOG;
            shellFile.append(endInfo);
            shellFile.append(LINE);

            String cpLog = "cp jmeter.log jmeter_" + i + ".log";
            shellFile.append(cpLog);
            shellFile.append(LINE);

            String sleep = "sleep " + sleepTime;
            if (SYSTEM_WINDOWS.equals(sys)) {
                sleep = "ping 1.1.1.1 -n " + sleepTime + " > nul";
            }
            shellFile.append(sleep);
            shellFile.append(LINE);
        }

        try {
            //生成自动运行脚本,根据设置系统windows & linux
            File file = new File(testDir.getAbsolutePath() + File.separator + RUN_TEST_FILE_LINUX);
            if (SYSTEM_WINDOWS.equals(sys)) {
                file = new File(testDir.getAbsolutePath() + File.separator + RUN_TEST_FILE_WIN);
            }
            FileWriter writer = new FileWriter(file);
            writer.write(shellFile.toString());
            writer.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }
}
