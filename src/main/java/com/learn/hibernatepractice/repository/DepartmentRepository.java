package com.learn.hibernatepractice.repository;

import com.learn.hibernatepractice.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
        extends JpaRepository<Department, Long> {
}
