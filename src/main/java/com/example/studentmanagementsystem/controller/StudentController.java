package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.dto.PagedResponseDTO;
import com.example.studentmanagementsystem.dto.StudentRequestDTO;
import com.example.studentmanagementsystem.dto.StudentResponseDTO;
import com.example.studentmanagementsystem.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/students")
@Tag(name = "Student APIs", description = "CRUD operations for students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    @Operation(summary = "Creating a new student")
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO requestDTO){
        log.info("API Call: Create Student. email={}",requestDTO.getEmail());
        StudentResponseDTO saved = studentService.saveStudent(requestDTO);
        log.info("API Success: Student Created. id={}",saved.getId());
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all students details")
    public ResponseEntity<PagedResponseDTO<StudentResponseDTO>> getAllStudent(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5")int size,
            @RequestParam(defaultValue = "name")String sortBy,
            @RequestParam(defaultValue = "asc")String sortDir
    ){
        log.info("API call: Fetch students. page={}, size={}, sortBy={}, sortDir={}",
                page, size, sortBy, sortDir);
        PagedResponseDTO<StudentResponseDTO> studentPage = studentService.getAllStudents(page, size, sortBy, sortDir);
        return ResponseEntity.ok(studentPage);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by their respective id")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id){
        log.info("API Call: Fetch Student. Id={}",id);
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update student details using their id")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long id,@Valid @RequestBody StudentRequestDTO requestDTO){
        log.info("API Call: Update Student. Id={}",id);
        return ResponseEntity.ok(studentService.updateStudent(id,requestDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student by giving their id")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        log.info("API Call: Delete Student. Id={}",id);
        studentService.deleteStudent(id);
        log.info("API Success: Student Deleted. Id={}",id);
        return ResponseEntity.noContent().build();
    }
}
