package com.navaz.course_demo.dto.response;

import com.navaz.course_demo.document.Course;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SearchCourseResponse {

    long total;
    List<CourseResponse> courses;

    public SearchCourseResponse(long totalHits, List<CourseResponse> courses) {
        this.total = totalHits;
        this.courses = courses;
    }
}
