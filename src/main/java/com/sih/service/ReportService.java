package com.sih.service;



import com.sih.entity.Report;
import com.sih.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final ReportRepository repository;

    public ReportService(ReportRepository repository) {
        this.repository = repository;
    }

    public Report createReport(Report report) {

        report.setStatus("PENDING");

        return repository.save(report);
    }

    public List<Report> getAllReports() {
        return repository.findAll();
    }

    public Report getReportById(Long id) {
        return repository.findById(id).orElse(null);
    }
}