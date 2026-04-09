package com.studenthealth.my_wellness_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.studenthealth.my_wellness_app.model.HealthRecord;
import com.studenthealth.my_wellness_app.repository.HealthRecordRepository;
import java.util.*;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {
    
    @Autowired
    private HealthRecordRepository healthRecordRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("totalRecords", healthRecordRepository.count());
        dashboard.put("upcomingAppointments", 0);
        dashboard.put("lastCheckup", "N/A");
        dashboard.put("message", "Welcome to Dashboard");
        return dashboard;
    }

    @GetMapping("/health-records")
    public List<HealthRecord> getHealthRecords() {
        return healthRecordRepository.findAll();
    }
}