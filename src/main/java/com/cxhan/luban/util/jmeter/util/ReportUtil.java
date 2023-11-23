package com.cxhan.luban.util.jmeter.util;

import java.io.*;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ReportUtil {
    private final static String JS_NAME = "dashboard.js";
    private final static String statisticsTable = "statisticsTable";
    private final static String JS = "js";
    public static Map<String, String> resultByThreads = new HashMap<>();

    public static void getJs(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println(filePath + "文件不存在");
            return;
        }
        if (!file.isDirectory()) {
            System.out.println(filePath + "不是目录");
            return;
        }
        findJs(file);
    }

    public static void findJs(File dir) {
        for (File subFile : Objects.requireNonNull(dir.listFiles())) {
            if (subFile.isFile()) {
                if (subFile.getName().endsWith(JS) && subFile.getName().equals(JS_NAME)) {
                    String name = subFile.getParentFile().getParentFile().getParentFile().getName();
                    resultByThreads.put(name, getSummary(subFile));
                    break;
                }
            } else {
                findJs(subFile);
            }
        }
    }

    public static String getSummary(File jsFile) {
        String summary = null;
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(Files.newInputStream(jsFile.toPath())));
            String line = "";
            while ((line = reader.readLine()) != null) {
                if (line.contains(statisticsTable)) {
                    break;
                }
            }
            summary = subLine(line);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return summary;
    }

    private static String subLine(String line) {
        int start = line.indexOf("{");
        int end = line.lastIndexOf("}");
        return line.substring(start, end + 1);
    }
}
