package com.student.management.controller;

import com.student.management.entity.Enrollment;
import com.student.management.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // 1️⃣ Enroll Student
    @PostMapping
    public Enrollment enrollStudent(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {

        return enrollmentService.enrollStudent(studentId, courseId);
    }

    // 2️⃣ Get All Enrollments
    @GetMapping
    public List<Enrollment> getAll() {
        return enrollmentService.getAllEnrollments();
    }

    // 3️⃣ Get by Student
    @GetMapping("/student/{id}")
    public List<Enrollment> getByStudent(@PathVariable Long id) {
        return enrollmentService.getByStudent(id);
    }

    // 4️⃣ Get by Course
    @GetMapping("/course/{id}")
    public List<Enrollment> getByCourse(@PathVariable Long id) {
        return enrollmentService.getByCourse(id);
    }
}
