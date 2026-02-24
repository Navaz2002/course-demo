package com.navaz.course_demo.controller;

import com.navaz.course_demo.dto.request.SearchRequest;
import com.navaz.course_demo.service.CourseService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@AllArgsConstructor
@RestController
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/search")
    public ResponseEntity<?> searchCourses(
            SearchRequest searchRequest
            ){

        return ResponseEntity.ok(courseService.searchCourses(searchRequest));

    }
}
