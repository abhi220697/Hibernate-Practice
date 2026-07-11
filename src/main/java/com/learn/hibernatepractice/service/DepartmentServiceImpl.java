package com.learn.hibernatepractice.service;

import com.learn.hibernatepractice.dto.department.DepartmentRequest;
import com.learn.hibernatepractice.dto.department.DepartmentResponse;
import com.learn.hibernatepractice.dto.department.DepartmentUpdateRequest;
import com.learn.hibernatepractice.entity.Department;
import com.learn.hibernatepractice.repository.DepartmentRepository;
import com.learn.hibernatepractice.util.DepartmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;

    @Override
    public DepartmentResponse create(DepartmentRequest request) {

        Department department = mapper.toEntity(request);

        department = repository.save(department);

        return mapper.toResponse(department);
    }

    @Override
    public DepartmentResponse getById(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        return mapper.toResponse(department);
    }

    @Override
    public Page<DepartmentResponse> getAll(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public DepartmentResponse update(
            Long id,
            DepartmentRequest request) {

        Department department = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        department.setName(request.getName());
        department.setHodName(request.getHodName());
        department.setBuilding(request.getBuilding());
        department.setDepartmentCode(request.getDepartmentCode());

        repository.save(department);

        return mapper.toResponse(department);
    }



    @Override
    public DepartmentResponse partialUpdate(
            Long id,
            DepartmentUpdateRequest request) {

        Department department = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        if (request.getName() != null)
            department.setName(request.getName());

        if (request.getHodName() != null)
            department.setHodName(request.getHodName());

        if (request.getBuilding() != null)
            department.setBuilding(request.getBuilding());

        if (request.getDepartmentCode() != null)
            department.setDepartmentCode(request.getDepartmentCode());

        repository.save(department);

        return mapper.toResponse(department);
    }

    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }
}