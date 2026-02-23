package com.example.studentmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String course;

    public StudentResponseDTO(){
    }

    public StudentResponseDTO(Long id, String name, String email, String course){
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

}
