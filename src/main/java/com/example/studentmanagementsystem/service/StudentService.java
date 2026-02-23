package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.dto.PagedResponseDTO;
import com.example.studentmanagementsystem.dto.StudentRequestDTO;
import com.example.studentmanagementsystem.dto.StudentResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {
    StudentResponseDTO saveStudent(StudentRequestDTO requestDTO);

    PagedResponseDTO<StudentResponseDTO> getAllStudents(int page, int size, String sortBy, String sortDir);

    StudentResponseDTO getStudentById(Long id);

    StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO);

    void deleteStudent(Long id);
}
