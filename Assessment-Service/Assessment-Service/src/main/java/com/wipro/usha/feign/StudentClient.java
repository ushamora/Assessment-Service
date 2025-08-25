package com.wipro.usha.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.usha.dto.StudentDto;

@FeignClient(name = "StudentService")
public interface StudentClient {
    @GetMapping("/api/v1/student/{id}")
    StudentDto getStudentById(@PathVariable Long id);
}
