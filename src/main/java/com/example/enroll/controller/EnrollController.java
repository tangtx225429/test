package com.example.enroll.controller;

import com.example.enroll.EnrollRecord;
import com.example.enroll.dto.EnrollDto;
import com.example.enroll.service.EnrollService;
import com.example.enroll.util.CsvParser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EnrollController {

    private final EnrollService service;

    public EnrollController(EnrollService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping(path = "/api/import", consumes = "application/json", produces = "application/json")
    @ResponseBody
    public List<EnrollRecord> importCsv(@RequestBody ImportRequest req) {
        List<EnrollDto> dtos = CsvParser.parse(req.getCsv());
        return service.processBatch(dtos);
    }

    @GetMapping("/api/search")
    @ResponseBody
    public List<EnrollRecord> search(@RequestParam(required = false) String studentId,
                                     @RequestParam(required = false) String courseId,
                                     @RequestParam(required = false) String courseName,
                                     @RequestParam(required = false) String courseType) {
        List<EnrollRecord> r = service.search(studentId, courseId, courseName, courseType);
        return r;
    }

    @GetMapping("/all")
    public String all(Model model) {
        List<EnrollRecord> all = service.getAll();
        model.addAttribute("records", all);
        return "index";
    }

    public static class ImportRequest {
        private String csv;

        public String getCsv() {
            return csv;
        }

        public void setCsv(String csv) {
            this.csv = csv;
        }
    }
}
