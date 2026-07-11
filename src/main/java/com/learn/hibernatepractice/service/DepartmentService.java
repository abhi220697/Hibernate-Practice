package com.learn.hibernatepractice.service;
import com.learn.hibernatepractice.dto.department.DepartmentRequest;
import com.learn.hibernatepractice.dto.department.DepartmentResponse;
import com.learn.hibernatepractice.dto.department.DepartmentUpdateRequest;
import org.springframework.data.domain.Page;

public interface DepartmentService {

    DepartmentResponse create(DepartmentRequest request);

    DepartmentResponse getById(Long id);

    Page<DepartmentResponse> getAll(
            int page,
            int size,
            String sortBy,
            String direction
    );

    DepartmentResponse update(
            Long id,
            DepartmentRequest request
    );

    DepartmentResponse partialUpdate(
            Long id,
            DepartmentUpdateRequest request
    );

    void delete(Long id);
}
