package com.learn.hibernatepractice.util;

import com.learn.hibernatepractice.entity.Student;
import com.learn.hibernatepractice.dto.student.StudentRequest;
import com.learn.hibernatepractice.dto.student.StudentResponse;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring",
        uses = AddressMapper.class
)
public interface StudentMapper {

    Student toEntity(StudentRequest request);


    StudentResponse toResponse(Student student);

}
