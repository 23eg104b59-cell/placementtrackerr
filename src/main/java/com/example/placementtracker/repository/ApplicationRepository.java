package com.example.placementtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.placementtracker.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // 🔍 Search by student name
    List<Application> findByStudentName(String studentName);

    // 🔍 Filter by status
    List<Application> findByStatus(String status);

}
