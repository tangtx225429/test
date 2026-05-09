package com.example.enroll.service;

import com.example.enroll.EnrollRecord;
import com.example.enroll.dto.EnrollDto;
import com.example.enroll.repository.InMemoryEnrollRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EnrollServiceImpl implements EnrollService {

    private final InMemoryEnrollRepository repository;

    public EnrollServiceImpl(InMemoryEnrollRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<EnrollRecord> processBatch(List<EnrollDto> dtos) {
        if (dtos == null) return Collections.emptyList();

        // dedupe by studentId+courseId, keep first occurrence
        LinkedHashMap<String, EnrollRecord> map = new LinkedHashMap<>();
        for (EnrollDto d : dtos) {
            if (d.getStudentId() == null || d.getCourseId() == null) continue;
            String key = d.getStudentId() + "|" + d.getCourseId();
            if (!map.containsKey(key)) {
                EnrollRecord r = new EnrollRecord(d.getStudentId(), d.getCourseId(), d.getCourseName(), d.getCourseType());
                map.put(key, r);
            }
        }

        List<EnrollRecord> list = new ArrayList<>(map.values());
        list.sort(Comparator.comparing(EnrollRecord::getStudentId).thenComparing(EnrollRecord::getCourseId));

        repository.saveAll(list);
        return list;
    }

    @Override
    public List<EnrollRecord> search(String studentId, String courseId, String courseName, String courseType) {
        return repository.search(studentId, courseId, courseName, courseType);
    }

    @Override
    public List<EnrollRecord> getAll() {
        return repository.findAll();
    }
}
