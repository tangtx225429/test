package com.example.enroll;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 处理选课记录的工具：去重、排序、打印
 */
public class EnrollProcessor {

    /**
     * 按 studentId+courseId 去重（保留首次出现），然后按 studentId asc, courseId asc 排序，逐行打印并返回处理后的列表
     */
    public static List<EnrollRecord> process(List<EnrollRecord> records) {
        if (records == null || records.isEmpty()) {
            return new ArrayList<>();
        }

        Map<String, EnrollRecord> map = new LinkedHashMap<>();
        for (EnrollRecord r : records) {
            if (r == null) continue;
            String key = (r.getStudentId() == null ? "" : r.getStudentId()) + "|" + (r.getCourseId() == null ? "" : r.getCourseId());
            if (!map.containsKey(key)) {
                map.put(key, r);
            }
        }

        List<EnrollRecord> list = new ArrayList<>(map.values());
        list.sort(Comparator.comparing(EnrollRecord::getStudentId, Comparator.nullsFirst(String::compareTo))
                .thenComparing(EnrollRecord::getCourseId, Comparator.nullsFirst(String::compareTo)));

        for (EnrollRecord r : list) {
            System.out.println(r.toString());
        }

        return list;
    }
}
