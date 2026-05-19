package com.example.coursemanagement.controllers;

import com.example.coursemanagement.models.dto.request.CourseCreateRequest;
import com.example.coursemanagement.models.dto.request.CourseUpdateRequest;
import com.example.coursemanagement.models.dto.response.ApiResponse;
import com.example.coursemanagement.services.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createCourse(@RequestBody CourseCreateRequest req) {

        courseService.createCourse(req);

        ApiResponse<?> response = new ApiResponse<>(true,"Tạo khóa học thành công!",null);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateCourse(@PathVariable Long id,@RequestBody CourseUpdateRequest req) {

        courseService.updateCourse(id, req);

        ApiResponse<?> response = new ApiResponse<>(true,"Cập nhật khóa học thành công!",null);

        return ResponseEntity.ok(response);
    }
}