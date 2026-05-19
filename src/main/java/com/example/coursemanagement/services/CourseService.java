package com.example.coursemanagement.services;

import com.example.coursemanagement.models.dto.request.CourseCreateRequest;
import com.example.coursemanagement.models.dto.request.CourseUpdateRequest;

public interface CourseService {
    void createCourse(CourseCreateRequest req);
    void updateCourse(Long id, CourseUpdateRequest req);
}
