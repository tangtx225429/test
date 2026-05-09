package com.example.enroll.repository;

import com.example.enroll.EnrollRecord;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryEnrollRepository {
    private final ConcurrentHashMap<String, EnrollRecord> store = new ConcurrentHashMap<>();

    private String key(String studentId, String courseId) {
        return studentId + "|" + courseId;
    }

    public void saveAll(Collection<EnrollRecord> records) {
        for (EnrollRecord r : records) {
            store.put(key(r.getStudentId(), r.getCourseId()), r);
        }
    }

    public List<EnrollRecord> findAll() {
        return new ArrayList<>(store.values());
    }

    public void clear() {
        store.clear();
    }

    public List<EnrollRecord> search(String studentId, String courseId, String courseName, String courseType) {
        List<EnrollRecord> out = new ArrayList<>();
        for (EnrollRecord r : store.values()) {
            boolean ok = true;
            if (studentId != null && !studentId.isBlank()) ok = r.getStudentId().contains(studentId);
            if (ok && courseId != null && !courseId.isBlank()) ok = r.getCourseId().contains(courseId);
            if (ok && courseName != null && !courseName.isBlank()) ok = r.getCourseName() != null && r.getCourseName().contains(courseName);
            if (ok && courseType != null && !courseType.isBlank()) ok = r.getCourseType() != null && r.getCourseType().contains(courseType);
            if (ok) out.add(r);
        }
        return out;
    }
}
