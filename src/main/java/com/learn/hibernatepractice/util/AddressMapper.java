package com.learn.hibernatepractice.util;

import com.learn.hibernatepractice.entity.Address;
import com.learn.hibernatepractice.dto.student.AddressRequest;
import com.learn.hibernatepractice.dto.student.AddressResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    Address toEntity(AddressRequest request);

    AddressResponse toResponse(Address address);

}
