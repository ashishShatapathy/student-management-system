package com.student.management.service;

import com.student.management.entity.Course;
import java.util.List;

public interface CourseService {

    Course saveCourse(Course course);

    List<Course> getAllCourses();
}
