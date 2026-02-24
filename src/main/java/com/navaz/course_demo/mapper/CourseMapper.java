package com.navaz.course_demo.mapper;

import com.navaz.course_demo.document.Course;
import com.navaz.course_demo.dto.response.CourseResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseResponse toDto(Course course);

    List<CourseResponse> toDto(List<Course> courses);
}
