package com.navaz.course_demo.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.navaz.course_demo.document.CourseDocument;
import com.navaz.course_demo.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;


@RequiredArgsConstructor
@Service
public class IndexingService implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(IndexingService.class);

    private final CourseRepository courseRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) {
        initiateIndexing();
    }

    public void initiateIndexing() {

        System.out.println("!!!!! INDEXING STARTING NOW !!!!!");
        try {
            InputStream inputStream = new ClassPathResource("sample-courses.json").getInputStream();
            List<CourseDocument> courses = objectMapper.readValue(inputStream, new TypeReference<>() {
            });

            courseRepository.saveAll(courses);
            System.out.println("!!!!! SUCCESSFULLY INDEXED " + courses.size() + " COURSES !!!!!");

        } catch (Exception e) {
            System.out.println("!!!!! INDEXING FAILED: " + e.getMessage() + " !!!!!");
            e.printStackTrace();
        }
    }
}
