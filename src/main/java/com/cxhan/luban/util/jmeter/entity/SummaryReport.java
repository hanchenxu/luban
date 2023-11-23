package com.cxhan.luban.util.jmeter.entity;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@Data
public class SummaryReport {

    private String label;
    private Integer samples;
    private Integer fail;
    private BigDecimal error;
    private BigDecimal average;
    private Integer min;
    private Integer max;
    private BigDecimal median;
    private BigDecimal pct90;
    private BigDecimal pct95;
    private BigDecimal pct99;
    private BigDecimal throughput;
    private BigDecimal received;
    private BigDecimal sent;
    private DecimalFormat df = new DecimalFormat("##.###");

    SummaryReport(JSONArray datalist) {
        this.label = (String) datalist.get(0);
        this.samples = (Integer) datalist.get(1);
        this.fail = (Integer) datalist.get(2);
        this.error = (BigDecimal) datalist.get(3);
        this.average = (BigDecimal) datalist.get(4);
        try {
            this.min = (Integer) datalist.get(5);
            this.max = (Integer) datalist.get(6);
            this.median = (BigDecimal) datalist.get(7);
            this.pct90 = (BigDecimal) datalist.get(8);
            this.pct95 = (BigDecimal) datalist.get(9);
            this.pct99 = (BigDecimal) datalist.get(10);
            this.throughput = (BigDecimal) datalist.get(11);
            this.received = (BigDecimal) datalist.get(12);
            this.sent = (BigDecimal) datalist.get(13);
        } catch (ClassCastException e) {
            this.pct90 = (BigDecimal) datalist.get(5);
            this.pct95 = (BigDecimal) datalist.get(6);
            this.pct99 = (BigDecimal) datalist.get(7);
            this.throughput = (BigDecimal) datalist.get(8);
            this.received = (BigDecimal) datalist.get(9);
            this.sent = (BigDecimal) datalist.get(10);
            this.min = (Integer) datalist.get(11);
            this.max = (Integer) datalist.get(12);
            this.median = (BigDecimal) datalist.get(13);
        }
    }

    public String[] getStringData() {
        String[] strings = new String[14];
        strings[0] = this.label;
        strings[1] = samples.toString();
        strings[2] = fail.toString();
        strings[3] = df.format(error);
        strings[4] = df.format(average);
        strings[5] = min.toString();
        strings[6] = max.toString();
        strings[7] = df.format(median);
        strings[8] = df.format(pct90);
        strings[9] = df.format(pct95);
        strings[10] = df.format(pct99);
        strings[11] = df.format(throughput);
        strings[12] = df.format(received);
        strings[13] = df.format(sent);
        return strings;
    }
}
