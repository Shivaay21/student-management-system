package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.dto.PagedResponseDTO;
import com.example.studentmanagementsystem.dto.StudentRequestDTO;
import com.example.studentmanagementsystem.dto.StudentResponseDTO;
import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.exception.DuplicateEmailException;
import com.example.studentmanagementsystem.exception.StudentNotFoundException;
import com.example.studentmanagementsystem.repository.StudentRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper){
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    //post
    public StudentResponseDTO saveStudent(StudentRequestDTO requestDTO){
        log.debug("Attempting to save student with email: {}", requestDTO.getEmail());

        if(studentRepository.existsByEmail(requestDTO.getEmail())){
            log.warn("Email already exists {}",requestDTO.getEmail());
            throw new DuplicateEmailException("Email already exists");
        }
        Student student = modelMapper.map(requestDTO,Student.class);
        Student saved = studentRepository.save(student);

        log.info("Student saved successfully with id: {}", saved.getId());
        return modelMapper.map(saved, StudentResponseDTO.class);
    }



    @Transactional(readOnly = true)
    @Override
    public PagedResponseDTO<StudentResponseDTO> getAllStudents(int page, int size, String sortBy, String sortDir){
        List<String> allowedSort = List.of("id","name","email","course");
        if(!allowedSort.contains(sortBy)) sortBy = "name"; //

        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending():
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        log.debug("Fetching students - page: {}, size: {}, sortBy: {}, sortDir: {}",
                page, size, sortBy, sortDir);

        Page<Student> studentPage = studentRepository.findAll(pageable);

        List<StudentResponseDTO> content = studentPage.stream().map(student ->
                        modelMapper.map(student, StudentResponseDTO.class))
                        .collect(Collectors.toList());


        return new PagedResponseDTO<>(
                content,
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalElements(),
                studentPage.getTotalPages(),
                studentPage.isLast(),
                studentPage.hasNext(),
                studentPage.hasPrevious()
        );
    }

    @Override
    public StudentResponseDTO getStudentById(Long id){
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                new StudentNotFoundException("Student not found with id: " + id));
        log.info("Student fetched with id: {}", id);
        return modelMapper.map(student, StudentResponseDTO.class);
    }
    @Override
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO){
        log.debug("Attempting to update student with id: {}", id);
        Student existing = studentRepository.findById(id)
                .orElseThrow(() ->
                new StudentNotFoundException("Student not found with id: " + id));
        if(!existing.getEmail().equals(requestDTO.getEmail())){
            if(studentRepository.existsByEmail(requestDTO.getEmail())){
                log.warn("Email already exists {}",requestDTO.getEmail());
                throw new DuplicateEmailException("Email already exists");
            }
        }
        modelMapper.map(requestDTO, existing);
        Student updated = studentRepository.save(existing);
        log.info("Student updated successfully with id: {}", updated.getId());
        return modelMapper.map(updated, StudentResponseDTO.class);
    }

    @Override
    public void deleteStudent(Long id) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> {
                        log.warn("Student not found with id {}", id);
        return new StudentNotFoundException("Student not found with id: " + id);
                        });
        studentRepository.delete(existing);
        log.info("Student deleted successfully with id: {}", id);
    }
}
