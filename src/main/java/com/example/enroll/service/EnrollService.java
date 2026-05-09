package com.example.enroll.service;

import com.example.enroll.EnrollRecord;
import com.example.enroll.dto.EnrollDto;

import java.util.List;

public interface EnrollService {
    List<EnrollRecord> processBatch(List<EnrollDto> dtos);

    List<EnrollRecord> search(String studentId, String courseId, String courseName, String courseType);

    List<EnrollRecord> getAll();
}
