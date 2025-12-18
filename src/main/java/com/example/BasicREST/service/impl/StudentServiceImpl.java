package com.example.BasicREST.service.impl;

import com.example.BasicREST.dto.AddStudentDto;
import com.example.BasicREST.dto.StudentDto;
import com.example.BasicREST.entity.Student;
import com.example.BasicREST.repository.StudentRepository;
import com.example.BasicREST.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    @Override
    public List<StudentDto> getAllStudents() {

        List<Student> students = studentRepository.findAll();

//        List<StudentDto> studentDtoList = new ArrayList<>();
//        for (Student student:students){
//            StudentDto studentDto = new StudentDto(student.getId(),student.getName(),student.getEmail()));
//            studentDtoList.add(studentDto);
//        }
//        return  studentDtoList;

//        List<StudentDto> studentDtoList = students
//                .stream()
//                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();
//        return studentDtoList;

        //we will use model mapper liabrary for data type conversion like studentDto -- student and vice versa


//        return students
//                .stream()
//                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();

        return students
                .stream()
                .map(student -> modelMapper.map(student,StudentDto.class))
                .toList();

    }

    private  final ModelMapper modelMapper;

    @Override
    public StudentDto getStudentByID(Long id){
        Student student =  studentRepository.findById(id).
                orElseThrow(()-> new IllegalArgumentException("Student not found"));
        return modelMapper.map(student,StudentDto.class); // student is source and StudentDto.class as destination

    }

    @Override
    public StudentDto createNewStudent(AddStudentDto addStudentDto) {
        Student newStudentData = modelMapper.map(addStudentDto,Student.class);
        Student student = studentRepository.save(newStudentData);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudentById(Long id,AddStudentDto addStudentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found with ID"+id));
         modelMapper.map(addStudentDto,student);
         student = studentRepository.save(student);
         return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudentBYId(Long id, Map<String, Object> updateBody) {
        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found with ID"+id));
        System.out.println("STUDENT UPDATE REPO"+updateBody);
        updateBody.forEach((field,value)->{
            switch (field){
                case "name" :
                    student.setName((String) value);  // casting to string
                    break;
                case "email" :
                    student.setEmail((String) value);
                    break;
                default:
                    throw  new IllegalArgumentException("Field not valid");
            }
        });
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent,StudentDto.class);

    }

}
