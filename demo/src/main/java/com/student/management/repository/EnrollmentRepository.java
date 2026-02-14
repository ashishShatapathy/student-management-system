package com.student.management.repository;

import com.student.management.entity.Enrollment;
import com.student.management.entity.Student;
import com.student.management.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudent(Student student);

    List<Enrollment> findByCourse(Course course);
}
