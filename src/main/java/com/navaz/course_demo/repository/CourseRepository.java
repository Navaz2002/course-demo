package com.navaz.course_demo.repository;

import com.navaz.course_demo.document.Course;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends ElasticsearchRepository<Course, String> {

}
