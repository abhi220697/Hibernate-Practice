package com.learn.hibernatepractice.service;

import com.learn.hibernatepractice.entity.Department;
import com.learn.hibernatepractice.entity.Student;
import com.learn.hibernatepractice.repository.DepartmentRepository;
import com.learn.hibernatepractice.repository.StudentRepository;
import com.learn.hibernatepractice.dto.student.StudentRequest;
import com.learn.hibernatepractice.dto.student.StudentResponse;
import com.learn.hibernatepractice.dto.student.StudentUpdateRequest;
import com.learn.hibernatepractice.util.StudentMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


@Service
public class studentServiceImpl implements StudentService {

    private final  StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final DepartmentRepository departmentRepository;

    public studentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper, DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public StudentResponse create(StudentRequest request) {

        Student student = studentMapper.toEntity(request);
        Department department = departmentRepository.findById(request.getDepartmentId()).
                orElseThrow(() ->  new RuntimeException("Department Not Found"));
        student.setDepartment(department);
        studentRepository.save(student);


        StudentResponse studentResponse  = studentMapper.toResponse(student);


        return studentResponse;
    }

    @Override
    public StudentResponse getById(Long id) {
        return null;
    }

    @Override
    public Page<StudentResponse> getAll(int page, int size, String sortBy, String direction) {
        return null;
    }

    @Override
    public StudentResponse update(Long id, StudentRequest request) {
        return null;
    }

    @Override
    public StudentResponse partialUpdate(Long id, StudentUpdateRequest request) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
