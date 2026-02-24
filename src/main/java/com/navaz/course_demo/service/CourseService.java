package com.navaz.course_demo.service;

import com.navaz.course_demo.document.Course;
import com.navaz.course_demo.dto.response.SearchCourseResponse;
import com.navaz.course_demo.mapper.CourseMapper;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.navaz.course_demo.dto.request.SearchRequest;
import lombok.AllArgsConstructor;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;

import org.springframework.data.domain.PageRequest;

import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@AllArgsConstructor
@Service
public class CourseService {

    private final ElasticsearchOperations elasticsearchOperations;
    private final CourseMapper courseMapper;


    public SearchCourseResponse searchCourses(SearchRequest searchRequest) {

        Criteria criteria = null;

        if (StringUtils.hasText(searchRequest.getQ())) {

            criteria = new Criteria("title").matches(searchRequest.getQ())
                    .or(new Criteria("description").matches(searchRequest.getQ()))
                    .or(new Criteria("title").fuzzy(searchRequest.getQ()));
        }


        if (searchRequest.getMinAge() != null) {
            Criteria c = new Criteria("minAge").greaterThanEqual(searchRequest.getMinAge());
            criteria = (criteria == null) ? c : criteria.and(c);
        }

        if (searchRequest.getMaxAge() != null) {
            Criteria c = new Criteria("maxAge").lessThanEqual(searchRequest.getMaxAge());
            criteria = (criteria == null) ? c : criteria.and(c);
        }

        if (searchRequest.getMinPrice() != null) {
            Criteria c = new Criteria("price").greaterThanEqual(searchRequest.getMinPrice());
            criteria = (criteria == null) ? c : criteria.and(c);
        }

        if (searchRequest.getMaxPrice() != null) {
            Criteria c = new Criteria("price").lessThanEqual(searchRequest.getMaxPrice());
            criteria = (criteria == null) ? c : criteria.and(c);
        }


        if (hasText(searchRequest.getCategory())) {
            Criteria c = new Criteria("category").is(searchRequest.getCategory());
            criteria = (criteria == null) ? c : criteria.and(c);
        }

        if (hasText(searchRequest.getType())) {
            Criteria c = new Criteria("type").is(searchRequest.getType());
            criteria = (criteria == null) ? c : criteria.and(c);
        }


        if (searchRequest.getStartDate() != null) {
            Criteria c = new Criteria("nextSessionDate")
                    .greaterThanEqual(searchRequest.getStartDate());
            criteria = (criteria == null) ? c : criteria.and(c);
        }


        Query query = (criteria == null)
                ? new CriteriaQuery(new Criteria())
                : new CriteriaQuery(criteria);

        Sort sortOrder = resolveSort(searchRequest.getSort());
        Pageable pageable = PageRequest.of(
                searchRequest.getPage(),
                searchRequest.getSize(),
                sortOrder
        );

        query.setPageable(pageable);


        SearchHits<Course> searchHits =
                elasticsearchOperations.search(query, Course.class);

        List<Course> courses = searchHits.stream()
                .map(SearchHit::getContent)
                .toList();

        return new SearchCourseResponse(
                searchHits.getTotalHits(),
                courseMapper.toDto(courses)
        );


    }


    private Sort resolveSort(String sort) {
        return switch (sort != null ? sort : "upcoming") {
            case "priceAsc" -> Sort.by(Sort.Direction.ASC, "price");
            case "priceDesc" -> Sort.by(Sort.Direction.DESC, "price");
            default -> Sort.by(Sort.Direction.ASC, "nextSessionDate");
        };
    }


    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }
}
