package com.wipro.usha.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.usha.dto.CourseDto;

@FeignClient(name = "CourseService")
public interface CourseClient {
    @GetMapping("/api/v1/course/{id}")
    CourseDto getCourseById(@PathVariable Long id);
}

