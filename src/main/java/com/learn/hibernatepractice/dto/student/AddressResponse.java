package com.learn.hibernatepractice.dto.student;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressResponse {

    private Long id;
    private String houseNumber;
    private String street;
    private String area;
    private String city;
    private String district;
    private String state;
    private String country;
    private String zipcode;
}
