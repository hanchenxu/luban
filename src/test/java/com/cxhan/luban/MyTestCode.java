package com.cxhan.luban;

import java.util.*;
import java.util.stream.Collectors;

public class MyTestCode {
    public static void main(String[] args) {
        Map<String, String[]> data = new HashMap<>();

        data.put("200_10_aa", new String[]{"200", "aa"});
        data.put("200_10_bb", new String[]{"200", "bb"});
        data.put("200_10_cc", new String[]{"200", "cc"});


        data.put("100_10_aa", new String[]{"100", "aa"});
        data.put("100_10_bb", new String[]{"100", "bb"});
        data.put("100_10_cc", new String[]{"100", "cc"});


        data.put("300_10_aa", new String[]{"300", "aa"});
        data.put("300_10_bb", new String[]{"300", "bb"});
        data.put("300_10_cc", new String[]{"300", "cc"});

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

        System.out.println(list);

        List<String> groupList = new ArrayList<>();
        List<Map.Entry<String, String[]>> a = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Map.Entry<String, String[]> temp = list.get(i);
            String key = temp.getKey();
            String sampleName = key.split("_")[2];
            if(!groupList.contains(sampleName)){
                groupList.add(sampleName);
            }
        }
        System.out.println(groupList);
        for (int i = 0; i < groupList.size(); i++) {
            String sampleName = groupList.get(i);
            for (int j = 0; j < list.size(); j++) {
                Map.Entry<String, String[]> temp = list.get(j);
                String key = temp.getKey();
                String value = temp.getValue()[0];
                if(key.split("_")[2].equals(sampleName)){
                    System.out.println(key + " : " + value);
                    a.add(temp);
                }
            }
        }
        System.out.println(a);
    }
}
