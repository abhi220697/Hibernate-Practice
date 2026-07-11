package com.learn.hibernatepractice.dto.department;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentResponse {

    private Long id;

    private String name;

    private String hodName;

    private String building;

    private String departmentCode;
}
