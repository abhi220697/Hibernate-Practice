package com.learn.hibernatepractice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name ="department")
@Getter
@Setter
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dept_name",nullable = false, unique = true)
    private String name;

    @Column(name ="hod_name", nullable = false)
    private String hodName;

    @Column(nullable = false)
    private String building;

    @Column(name = "dept_code", nullable = false)
    private String departmentCode;

    @OneToMany(cascade = CascadeType.ALL , mappedBy = "department")
    private List<Student> students =  new ArrayList<>();



}
