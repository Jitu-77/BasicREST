package com.example.BasicREST.controller;

import com.example.BasicREST.dto.AddStudentDto;
import com.example.BasicREST.dto.StudentDto;
import com.example.BasicREST.entity.Student;
import com.example.BasicREST.repository.StudentRepository;
import com.example.BasicREST.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {
    @GetMapping("/check/{id}/{name}")
    public String checkPathVariable(@PathVariable Long id,@PathVariable String name){
        return "CHECK THIS ID as "+id+" and name as "+name;
    }

//    Directly connecting Repository and controller
//    private final StudentRepository studentRepository;
//
//    public StudentController(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }


//    @GetMapping("/student")
//    public StudentDto getStudent(){
//        return  new StudentDto(1L,"JP","ad@gmail.com");
//    }


//    Directly connecting persistance layer with controller layer
//    @GetMapping("/student")
//    public List<Student> getStudent(){
//        return  studentRepository.findAll();
//    }

    private final StudentService studentService;

//    @GetMapping("/student")
//    public List<StudentDto> getStudent(){
//        return  studentService.getAllStudents();
//    }

//    @GetMapping("/student")
    @GetMapping
        public ResponseEntity<List<StudentDto>>  getStudent(){
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
//        or
        return  ResponseEntity.ok(studentService.getAllStudents());
    }

//    @GetMapping("/student/{id}")
    @GetMapping("/{id}")
       public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getStudentByID(id));
    }

//    @PostMapping("/student")
    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentDto addStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentById(@PathVariable Long id,@RequestBody @Valid AddStudentDto addStudentDto){
        return ResponseEntity.ok( studentService.updateStudentById(id,addStudentDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudentBYId(@PathVariable Long id,@RequestBody Map<String,Object> updateBody){
        return ResponseEntity.ok( studentService.updatePartialStudentBYId(id,updateBody));
    }
}
