package com.cxhan.luban.util.jmeter;

import com.cxhan.luban.util.jmeter.util.ConfigUtil;
import com.cxhan.luban.util.jmeter.util.ExcelUtil;
import com.cxhan.luban.util.jmeter.util.JmxUtil;

import java.io.File;
import java.util.List;
import java.util.Map;

public class MainRun {
    public static void main(String[] args) {
        System.out.println("==========性能测试脚本处理工具执行开始==========");
        String jmxFile = "src/main/java/com/cxhan/luban/util/jmeter/demo/demo.jmx";
        String configFile = "src/main/java/com/cxhan/luban/util/jmeter/demo/runConfig.properties";
        String runResult = "";
        // 构造可被调度的 jmx 文件 和 调度用 shell 脚本
        runResult = createExecuteFile(jmxFile,configFile);

        // 将多次执行结果汇总生成excel
        String reportFileName = "report.xlsx";
        String reportDir = "src/main/java/com/cxhan/luban/util/jmeter/demo";
//        runResult = createReportFile(reportFileName,reportDir);
        System.out.println(runResult);
        System.out.println("==========性能测试脚本处理工具执行结束==========");
    }

    public static void runByJar(String runType,String jmxOrReportFile,String configFileOrReportPath){
        System.out.println("==========性能测试脚本处理工具执行开始==========");
        String runResult = "";
        if(runType.equals("test")){
            System.out.println("开始构造可被调度的 jmx 文件 和 调度用 shell 脚本");
            runResult = createExecuteFile(jmxOrReportFile,configFileOrReportPath);
        }
        if(runType.equals("report")){
            System.out.println("开始将多次执行结果汇总生成excel");
            runResult = createReportFile(jmxOrReportFile,configFileOrReportPath);
        }
        System.out.println(runResult);
        System.out.println("==========性能测试脚本处理工具执行结束==========");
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

    public static String createReportFile(String reportFileName,String reportDir) {
        File file = new File(reportDir);
        if(!file.isDirectory()){
            return "报告集合目录不是一个有效的目录，请检查";
        }
        List<Map.Entry<String, String[]>> data = ExcelUtil.getData(reportDir);
        ExcelUtil.createExcel(reportDir,reportFileName, data);
        return "报告汇总完成，报告位于："+reportDir;
    }
}
