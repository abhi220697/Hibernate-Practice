package com.learn.hibernatepractice.dto.student;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentUpdateRequest {

    private String firstName;

    private String lastName;

    private String email;

    private Integer age;


    private String phoneNumber;

    private LocalDate dateOfBirth;

    private Double cgpa;

}
