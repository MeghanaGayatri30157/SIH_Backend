package com.sih.controller;


import com.sih.entity.Report;
import com.sih.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @PostMapping
    public Report createReport(
            @RequestBody Report report) {

        return service.createReport(report);
    }

    @GetMapping
    public List<Report> getAllReports() {
        return service.getAllReports();
    }

    @GetMapping("/{id}")
    public Report getReport(@PathVariable Long id) {
        return service.getReportById(id);
    }
}