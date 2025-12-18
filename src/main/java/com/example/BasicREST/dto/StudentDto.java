package com.example.BasicREST.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Data  automatically converts this to getters setters and all others
//as provided by generators
//@AllArgsConstructor will create all argument wala constructor
@Data
@AllArgsConstructor
@NoArgsConstructor //Error --
// Failed to instantiate instance of destination com.example.BasicREST.dto.StudentDto.
// Ensure that com.example.BasicREST.dto.StudentDto has a non-private no-argument constructor.
public class StudentDto {
    private Long id;
    private String name;
    private String email;
}
