package com.navaz.course_demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class CourseResponse {

    private String id;
    private String title;
    private String category;
    private Double price;
    private Instant nextSessionDate;
}
