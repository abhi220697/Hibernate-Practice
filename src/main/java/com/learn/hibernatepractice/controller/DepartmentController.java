package com.learn.hibernatepractice.controller;

import com.learn.hibernatepractice.dto.department.DepartmentRequest;
import com.learn.hibernatepractice.dto.department.DepartmentResponse;
import com.learn.hibernatepractice.dto.department.DepartmentUpdateRequest;
import com.learn.hibernatepractice.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponse create(
            @Valid @RequestBody DepartmentRequest request) {

        return departmentService.create(request);
    }

    @GetMapping("/{id}")
    public DepartmentResponse getById(@PathVariable Long id) {

        return departmentService.getById(id);
    }

    @GetMapping
    public Page<DepartmentResponse> getAll(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String direction) {

        return departmentService.getAll(
                page,
                size,
                sortBy,
                direction
        );
    }

    @PutMapping("/{id}")
    public DepartmentResponse update(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequest request) {

        return departmentService.update(id, request);
    }

    @PatchMapping("/{id}")
    public DepartmentResponse partialUpdate(
            @PathVariable Long id,
            @RequestBody DepartmentUpdateRequest request) {

        return departmentService.partialUpdate(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        departmentService.delete(id);
    }
}
