package com.example.BasicREST.service;

import com.example.BasicREST.dto.AddStudentDto;
import com.example.BasicREST.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentByID(Long id);

    StudentDto createNewStudent(AddStudentDto addStudentDto);

    void deleteStudentById(Long id);

    StudentDto updateStudentById(Long id,AddStudentDto addStudentDto);

    StudentDto updatePartialStudentBYId(Long id, Map<String, Object> updateBody);
}
