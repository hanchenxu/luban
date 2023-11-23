package com.cxhan.luban.util.jmeter.util;

import com.cxhan.luban.util.jmeter.entity.Jmx;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.dom4j.io.XMLWriter;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class JmxUtil {
    /***
     * 读取输入的 jmx 文件并根据配置文件内容生成新的可被调度执行的 jmx 文件 和 调度用 shell 脚本
     * @param jmxFile
     * @return
     */
    public static String readJmxFileToExecuteFile(File jmxFile) {
        String jmxFileName = jmxFile.getName();
        System.out.println("读取到的Jmx文件名称为：" + jmxFileName);
        // 创建saxReader对象
        SAXReader reader = new SAXReader();
        try {
            Document document = reader.read(jmxFile);
            Element root = document.getRootElement();

            Element testPlan = root.element("hashTree").element("TestPlan");
            String testPlanName = testPlan.attributeValue("testname");

            System.out.println("开始处理的测试计划名称为：" + testPlanName);

            Element threadGroup = root.element("hashTree").element("hashTree").element("ThreadGroup");
            String threadGroupName = threadGroup.attributeValue("testname");
            System.out.println("开始处理的线程组名称为：" + threadGroupName);

            String runMode = ConfigUtil.get("run.mode");
            System.out.println("配置文件中指定的运行方式为：" + runMode);

            // 按次数执行
            if (runMode.equals("cycle")) {
                runByCycle(threadGroup);
            }
            // 按时间执行
            else if (runMode.equals("time")) {
                runByTime(threadGroup);
            } else {
                return "Err：运行方式错误，run.mode=" + ConfigUtil.get("run.mode") + "，目前只支持：cycle & time";
            }

            // 新的可被调度执行的 jmx 文件 和 调度用 shell 脚本构造
            String publicPath = ConfigUtil.get("run.file.directory");
            String testPath = publicPath + "/" + jmxFileName.substring(0, jmxFileName.lastIndexOf(".")) + "-" + System.currentTimeMillis();
            File testDir = new File(testPath);
            testDir.mkdir();

            boolean createExecuteJmxResult = createExecuteJmxFile(testDir, root);
            boolean createExecuteShellResult = createExecuteShellFile(testDir);

            if (createExecuteJmxResult && createExecuteShellResult) {
                return "执行完成，新生成的文件位于：" + testDir.getAbsolutePath();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Err：发生未知错误！";
    }

    /**
     * 按次数运行
     *
     * @param threadGroup
     */
    public static void runByCycle(Element threadGroup) {
        // 关闭调度器和次数永远循环
        List<Element> boolProps = threadGroup.elements("boolProp");
        for (Element boolProp : boolProps) {
            // 修改ThreadGroup.scheduler的值<boolProp name="ThreadGroup.scheduler">true</boolProp>
            if (Jmx.SCHEDULER.equals(boolProp.attributeValue("name"))) {
                boolProp.setText("false");
                System.out.println("按次数执行时，调度器设置为【false】");
            }
        }

        // 关闭循环开关并设置执行次数
        Element elementProp = threadGroup.element("elementProp");
        Element continueForever = elementProp.element("boolProp");
        // 修改<boolProp name="LoopController.continue_forever">false</boolProp>
        continueForever.setText("false");
        System.out.println("按次数执行时，循环次数【永远】选项设置为【false】");

        Element loops = elementProp.element("stringProp");
        // 修改<stringProp name="LoopController.loops">3</stringProp>
        loops.setText(ConfigUtil.get(Jmx.LOOPS));
        System.out.println("按次数执行时，执行次数设置成功：" + ConfigUtil.get(Jmx.LOOPS));


        // 修改执行参数
        List<Element> stringProps = threadGroup.elements("stringProp");
        for (Element stringProp : stringProps) {
            // 设置并发数
            if (Jmx.NUM_THREADS.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.NUM_THREADS));
                System.out.println("设置线程数：" + ConfigUtil.get(Jmx.NUM_THREADS));
            }
            // 设置间隔启动时间
            if (Jmx.RAMP_TIME.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.RAMP_TIME));
                System.out.println("设置间隔启动时间：" + ConfigUtil.get(Jmx.RAMP_TIME));
            }
            // 设置循环次数
            if (Jmx.LOOPS.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.LOOPS));
                System.out.println("设置循环次数：" + ConfigUtil.get(Jmx.LOOPS));
            }
        }
    }

    /**
     * 按时间运行
     *
     * @param threadGroup
     */
    public static void runByTime(Element threadGroup) {
        // 打开调度器
        List<Element> boolProps = threadGroup.elements("boolProp");
        for (Element boolProp : boolProps) {
            // 修改ThreadGroup.scheduler的值<boolProp name="ThreadGroup.scheduler">true</boolProp>
            if (Jmx.SCHEDULER.equals(boolProp.attributeValue("name"))) {
                boolProp.setText("true");
                System.out.println("按时间执行时，调度器设置为【true】");
            }
        }

        // 打开循环开关
        // 修改"LoopController.continue_forever的值<boolProp name="LoopController.continue_forever">false</boolProp>
        Element elementProp = threadGroup.element("elementProp");
        Element continueForever = elementProp.element("boolProp");
        continueForever.setText("true");
        System.out.println("按时间执行时，循环次数【永远】选项设置为【true】");

        // 修改执行参数
        List<Element> stringProps = threadGroup.elements("stringProp");
        for (Element stringProp : stringProps) {
            // 设置并发数
            if (Jmx.NUM_THREADS.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.NUM_THREADS));
                System.out.println("设置线程数：" + ConfigUtil.get(Jmx.NUM_THREADS));
            }
            // 设置间隔启动时间
            if (Jmx.RAMP_TIME.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.RAMP_TIME));
                System.out.println("设置启动间隔：" + ConfigUtil.get(Jmx.RAMP_TIME));
            }
            // 设置持续时间
            if (Jmx.DURATION.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.DURATION));
                System.out.println("设置持续时间：" + ConfigUtil.get(Jmx.DURATION));
            }
            // 设置启动延迟时间
            if (Jmx.DELAY.equals(stringProp.attributeValue("name"))) {
                stringProp.setText(ConfigUtil.get(Jmx.DELAY));
                System.out.println("设置启动延迟：" + ConfigUtil.get(Jmx.DELAY));
            }
        }
    }

    /***
     * 构造新的可被调度执行的 jmx 文件
     * @param testDir
     * @param root
     * @return
     */
    public static boolean createExecuteJmxFile(File testDir, Element root) {
        try {
            XMLWriter xmlWriter = new XMLWriter(new FileWriter(testDir.getAbsoluteFile() + File.separator + ShellUtil.JMETER_TEST_FILE));
            xmlWriter.write(root);
            xmlWriter.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /***
     * 构造调度用 shell 脚本
     * @param testDir
     * @return
     */
    public static boolean createExecuteShellFile(File testDir) {
        return ShellUtil.createExecuteShell(testDir);
    }
}
