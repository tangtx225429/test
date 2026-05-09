package com.example.enroll.util;

import com.example.enroll.dto.EnrollDto;

import java.util.ArrayList;
import java.util.List;

public class CsvParser {

    public static List<EnrollDto> parse(String csvText) {
        List<EnrollDto> out = new ArrayList<>();
        if (csvText == null) return out;
        String[] lines = csvText.split("\r?\n");
        for (String line : lines) {
            if (line == null) continue;
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length < 3) continue;
            String studentId = parts[0].trim();
            String courseId = parts[1].trim();
            String courseName = parts[2].trim();
            String courseType = parts.length >= 4 ? parts[3].trim() : null;
            EnrollDto d = new EnrollDto(studentId, courseId, courseName, courseType);
            out.add(d);
        }
        return out;
    }
}
