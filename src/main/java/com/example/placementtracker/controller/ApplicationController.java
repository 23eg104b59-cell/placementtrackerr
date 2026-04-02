package com.example.placementtracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

import com.example.placementtracker.model.Application;
import com.example.placementtracker.repository.ApplicationRepository;

@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"}) // ✅ Fixed for both ports
@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository repository;

    @GetMapping
    public List<Application> getAllApplications() {
        return repository.findAll();
    }

    @PostMapping
    public Application addApplication(@RequestBody Application app) {
        return repository.save(app);
    }

    @PutMapping("/{id}")
    public Application updateStatus(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        Application app = repository.findById(id).orElseThrow(() -> new RuntimeException("Application not found"));
        app.setStatus(payload.get("status"));
        return repository.save(app);
    }

    @DeleteMapping("/{id}")
    public void deleteApplication(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PostMapping("/student/{search}")
    public List<Application> searchStudent(@PathVariable String search) {
        return repository.findByStudentName(search);
    }

    @GetMapping("/status/{status}")
    public List<Application> filterStatus(@PathVariable String status) {
        return repository.findByStatus(status);
    }
}