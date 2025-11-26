package com.example.account_service.feign;

import com.example.account_service.dtoo.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "department-service")
public interface DepartmentClient {
    @GetMapping("/departments/{id}")
    DepartmentDto getDepartment(@PathVariable("id") Long id);
}

