package com.learn.hibernatepractice.service;

import com.learn.hibernatepractice.dto.student.StudentRequest;
import com.learn.hibernatepractice.dto.student.StudentResponse;
import com.learn.hibernatepractice.dto.student.StudentUpdateRequest;
import org.springframework.data.domain.Page;

public interface StudentService {

    StudentResponse create(StudentRequest request);

    StudentResponse getById(Long id);

    Page<StudentResponse> getAll(
            int page,
            int size,
            String sortBy,
            String direction);

    StudentResponse update(
            Long id,
            StudentRequest request);

    StudentResponse partialUpdate(
            Long id,
            StudentUpdateRequest request);

    void delete(Long id);

}
