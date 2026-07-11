package com.learn.hibernatepractice.controller;

import com.learn.hibernatepractice.service.StudentService;
import com.learn.hibernatepractice.dto.student.StudentRequest;
import com.learn.hibernatepractice.dto.student.StudentResponse;
import com.learn.hibernatepractice.dto.student.StudentUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public StudentResponse create(
            @Valid
            @RequestBody StudentRequest request){

        return studentService.create(request);
    }

    @GetMapping("/{id}")
    public StudentResponse getById(
            @PathVariable Long id){

        return studentService.getById(id);
    }

    @GetMapping
    public Page<StudentResponse> getAll(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction){

        return studentService.getAll(
                page,
                size,
                sortBy,
                direction);
    }

    @PutMapping("/{id}")
    public StudentResponse update(

            @PathVariable Long id,

            @Valid
            @RequestBody StudentRequest request){

        return studentService.update(id,request);
    }

    @PatchMapping("/{id}")
    public StudentResponse partialUpdate(

            @PathVariable Long id,

            @RequestBody StudentUpdateRequest request){

        return studentService.partialUpdate(id,request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        studentService.delete(id);
    }

}
