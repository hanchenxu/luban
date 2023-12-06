package com.cxhan.luban.util.jmeter.util;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cxhan.luban.util.jmeter.entity.SummaryReport;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户将多次性能测试结果汇总成一个excel表格中便于输出性能测试报告
 */
public class ExcelUtil {
    private final static String REQUEST = "Request";
    private final static String EXECUTIONS = "Executions";
    private final static String RESPONSETIME = "Response Time(ms)";
    private final static String THROUGHPUT = "Throughput";
    private final static String NETWORK = "Network(KB/sec)";
    private final static String THREADS = "并发数_执行次数/时间";
    private final static String LABEL = "Label";
    private final static String SAMPLES = "#Samples";
    private final static String FAIL = "Fail";
    private final static String ERROR = "Error%";
    private final static String AVERAGE = "Average";
    private final static String MIN = "Min";
    private final static String MAX = "Max";
    private final static String MEDIAN = "Median";
    private final static String PCT90 = "90th pct";
    private final static String PCT95 = "95th pct";
    private final static String PCT99 = "99th pct";
    private final static String THROUGHPUTS = "Transactions/s";
    private final static String RECEIVED = "Received";
    private final static String SENT = "Sent";

    /**
     * 构造excel文件
     *
     * @param reportFileName excel文件名称
     * @param dataMap        excel文件内容
     */
    public static void createExcel(String reportDir, String reportFileName, List<Map.Entry<String, String[]>> dataMap) {
        // 创建新的Excel 工作簿
        XSSFWorkbook workbook = new XSSFWorkbook();

        // 在Excel工作簿中建一工作表，其名为缺省值
        XSSFSheet sheet = workbook.createSheet();

        // 合并单元格
        CellRangeAddress cra00 = new CellRangeAddress(0, 0, 0, 14);
        sheet.addMergedRegion(cra00);
        CellRangeAddress cra10 = new CellRangeAddress(1, 1, 0, 1);
        sheet.addMergedRegion(cra10);
        CellRangeAddress cra11 = new CellRangeAddress(1, 1, 2, 4);
        sheet.addMergedRegion(cra11);
        CellRangeAddress cra12 = new CellRangeAddress(1, 1, 5, 11);
        sheet.addMergedRegion(cra12);
//        CellRangeAddress cra13 = new CellRangeAddress(1, 1, 12, 12);
//        sheet.addMergedRegion(cra13);
        CellRangeAddress cra14 = new CellRangeAddress(1, 1, 13, 14);
        sheet.addMergedRegion(cra14);

        // 第一行
        // 标题：当前版本数据
        XSSFRow row0 = sheet.createRow(0);
        XSSFCell cell00 = row0.createCell(0);
        // 设置表格样式
        // 设置excel头（第一行）的头名称
        cell00.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        cell00.setCellValue("性能测试结果统计");
        // 第二行
        // Request，Executions,Response Time(ms),Network(KB/sec)
        XSSFRow row1 = sheet.createRow(1);
        XSSFCell row1cell0 = row1.createCell(0);
        row1cell0.setCellType(CellType.STRING);
        row1cell0.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row1cell0.setCellValue(REQUEST);

        XSSFCell row1cell2 = row1.createCell(2);
        row1cell2.setCellType(CellType.STRING);
        row1cell2.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row1cell2.setCellValue(EXECUTIONS);

        XSSFCell row1cell4 = row1.createCell(5);
        row1cell4.setCellType(CellType.STRING);
        row1cell4.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row1cell4.setCellValue(RESPONSETIME);

        XSSFCell row1cell5 = row1.createCell(12);
        row1cell5.setCellType(CellType.STRING);
        row1cell5.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row1cell5.setCellValue(THROUGHPUT);

        XSSFCell row1cell6 = row1.createCell(13);
        row1cell6.setCellType(CellType.STRING);
        row1cell6.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row1cell6.setCellValue(NETWORK);

        //第三行
        XSSFRow row3 = sheet.createRow(2);
        XSSFCell row3cell0 = row3.createCell(0);
        row3cell0.setCellType(CellType.STRING);
        row3cell0.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell0.setCellValue(THREADS);

        XSSFCell row3cell1 = row3.createCell(1);
        row3cell1.setCellType(CellType.STRING);
        row3cell1.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell1.setCellValue(LABEL);

        XSSFCell row3cell2 = row3.createCell(2);
        row3cell2.setCellType(CellType.STRING);
        row3cell2.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell2.setCellValue(SAMPLES);

        XSSFCell row3cell3 = row3.createCell(3);
        row3cell3.setCellType(CellType.STRING);
        row3cell3.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell3.setCellValue(FAIL);

        XSSFCell row3cell4 = row3.createCell(4);
        row3cell4.setCellType(CellType.STRING);
        row3cell4.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell4.setCellValue(ERROR);

        XSSFCell row3cell5 = row3.createCell(5);
        row3cell5.setCellType(CellType.STRING);
        row3cell5.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell5.setCellValue(AVERAGE);

        XSSFCell row3cell6 = row3.createCell(6);
        row3cell6.setCellType(CellType.STRING);
        row3cell6.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell6.setCellValue(MIN);

        XSSFCell row3cell7 = row3.createCell(7);
        row3cell7.setCellType(CellType.STRING);
        row3cell7.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell7.setCellValue(MAX);

        XSSFCell row3cell8 = row3.createCell(8);
        row3cell8.setCellType(CellType.STRING);
        row3cell8.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell8.setCellValue(MEDIAN);

        XSSFCell row3cell9 = row3.createCell(9);
        row3cell9.setCellType(CellType.STRING);
        row3cell9.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell9.setCellValue(PCT90);

        XSSFCell row3cell10 = row3.createCell(10);
        row3cell10.setCellType(CellType.STRING);
        row3cell10.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell10.setCellValue(PCT95);

        XSSFCell row3cell11 = row3.createCell(11);
        row3cell11.setCellType(CellType.STRING);
        row3cell11.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell11.setCellValue(PCT99);

        XSSFCell row3cell12 = row3.createCell(12);
        row3cell12.setCellType(CellType.STRING);
        row3cell12.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell12.setCellValue(THROUGHPUTS);

        XSSFCell row3cell13 = row3.createCell(13);
        row3cell13.setCellType(CellType.STRING);
        row3cell13.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell13.setCellValue(RECEIVED);

        XSSFCell row3cell14 = row3.createCell(14);
        row3cell14.setCellType(CellType.STRING);
        row3cell14.getCellStyle().setAlignment(HorizontalAlignment.CENTER);
        row3cell14.setCellValue(SENT);

        // 添加数据
        int n = 0;
        for (int i = 0; i < dataMap.size(); i++) {
            Map.Entry<String, String[]> data = dataMap.get(i);
            // 在索引2的位置创建行
            XSSFRow rowValue = sheet.createRow(n + 3);
            String key = data.getKey();
            String[] dataList = data.getValue();
            XSSFCell cell = rowValue.createCell(0);
            // 定义单元格为字符串类型
            cell.setCellType(CellType.NUMERIC);
            // 在单元格中输入一些内容
            cell.setCellValue(key);
            for (int j = 0; j < dataList.length; j++) {
                // 在索引0的位置创建单元格（左上端）
                XSSFCell cellX = rowValue.createCell(j + 1);
                // 定义单元格为字符串类型
                cellX.setCellType(CellType.NUMERIC);
                // 在单元格中输入一些内容
                cellX.setCellValue(dataList[j]);
            }
            n++;
        }
        try {
            // 新建一输出文件流
            FileOutputStream fos = new FileOutputStream(reportDir + "/" + reportFileName);
            // 把相应的Excel 工作簿存盘
            workbook.write(fos);
            fos.flush();
            // 操作结束，关闭文件
            fos.close();
            workbook.close();
//            System.out.println("已导出文件：" + reportFileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 解析报告结果数据json字符串，获取性能测试数据
     *
     * @param jsonString
     * @return
     */
    public static List<String[]> parseData(String jsonString) {
        JSONObject json = JSONObject.parseObject(jsonString);
        JSONArray items = (JSONArray) json.get("items");
        List<String[]> datalist = new ArrayList<>();
        for (Object object : items) {
            JSONObject item = (JSONObject) object;
            JSONArray data = (JSONArray) item.get("data");
            String[] dataString;
            SummaryReport sum = new SummaryReport(data);
            dataString = sum.getStringData();
            datalist.add(dataString);
        }
        return datalist;
    }

    public static List<Map.Entry<String, String[]>> getData(String reportDir) {
        Map<String, String[]> data = new HashMap<>();
        ReportUtil.getJs(reportDir);
        Map<String, String> result = ReportUtil.resultByThreads;
        for (String key : result.keySet()) {
            String sumString = result.get(key);
            List<String[]> sums = parseData(sumString);
            for (String[] sum : sums) {
                String keyNow = key + "_" + sum[0];
                data.put(keyNow, sum);
            }
        }
        List<Map.Entry<String, String[]>> list = new ArrayList<>(data.entrySet());
        // 使用list.sort()排序，按key排序
        list.sort(new Comparator<Map.Entry<String, String[]>>() {
            @Override
            public int compare(Map.Entry<String, String[]> o1, Map.Entry<String, String[]> o2) {
                int res = Integer.parseInt(o1.getKey().split("_")[0]) - Integer.parseInt(o2.getKey().split("_")[0]);
                if (res > 0) {
                    return 1;
                } else if (res < 0) {
                    return -1;
                }
                return 0;
            }
        });

        List<String> groupList = new ArrayList<>();
        List<Map.Entry<String, String[]>> resultList = new ArrayList<>();
        // 获取取样器名称分组
        for (int i = 0; i < list.size(); i++) {
            Map.Entry<String, String[]> temp = list.get(i);
            String key = temp.getKey();
            String sampleName = key.split("_")[2];
            if (!groupList.contains(sampleName)) {
                groupList.add(sampleName);
            }
        }
        // 按取样器名称分组写入新的list
        for (int i = 0; i < groupList.size(); i++) {
            String sampleName = groupList.get(i);
            for (int j = 0; j < list.size(); j++) {
                Map.Entry<String, String[]> temp = list.get(j);
                String key = temp.getKey();
                if (key.split("_")[2].equals(sampleName)) {
                    resultList.add(temp);
                }
            }
        }
        return resultList;
    }
}
