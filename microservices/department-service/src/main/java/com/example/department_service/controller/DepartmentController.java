package com.example.department.controller;

import com.example.department_service.entity.Department;
import com.example.department_service.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentRepository repo;

    @PostMapping
    public Department create(@RequestBody Department department) {
        return repo.save(department);
    }

    @GetMapping("/{id}")
    public Department get(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @GetMapping
    public List<Department> getAll() {
        return repo.findAll();
    }
}
