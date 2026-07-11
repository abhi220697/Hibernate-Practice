package com.learn.hibernatepractice.dto.department;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String hodName;

    @NotBlank
    private String building;

    @NotBlank
    private String departmentCode;
}