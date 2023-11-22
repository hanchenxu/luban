package com.cxhan.luban.util.jmeter;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Properties;

/**
 * 读取配置文件内容
 */
public class ConfigUtil {

    // 配置
    private static Properties properties;

    static {
        properties = new Properties();
        properties.setProperty("ThreadGroup.num_threads", "${__P(numThreads,1)}");
        properties.setProperty("ThreadGroup.ramp_time", "${__P(rampTime,1)}");
        properties.setProperty("LoopController.loops", "${__P(loops,1)}");
        properties.setProperty("LoopController.continue_forever", "false");
        properties.setProperty("ThreadGroup.scheduler", "false");
        properties.setProperty("ThreadGroup.duration", "${__P(duration,1)}");
        properties.setProperty("ThreadGroup.delay", "${__P(delay,1)}");
    }

    public static void readConfigFile(File configFile) {
        try {
            // 读取配置文件内容
            InputStream in = Files.newInputStream(configFile.toPath());
            InputStreamReader reader = new InputStreamReader(in, StandardCharsets.UTF_8);

            // 加载属性列表
            properties.load(reader);

            // 关闭文件流
            in.close();
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
