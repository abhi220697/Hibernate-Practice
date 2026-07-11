package com.learn.hibernatepractice.dto.student;
import lombok.*;

import java.time.LocalDate;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private Integer age;

    private String phoneNumber;

    private LocalDate dateOfBirth;

    private BigDecimal cgpa;

    private AddressResponse address;
}