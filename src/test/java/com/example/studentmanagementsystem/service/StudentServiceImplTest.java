package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.dto.StudentRequestDTO;
import com.example.studentmanagementsystem.dto.StudentResponseDTO;
import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.exception.DuplicateEmailException;
import com.example.studentmanagementsystem.exception.StudentNotFoundException;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;
    private ModelMapper modelMapper = new ModelMapper();

    @InjectMocks
    private StudentServiceImpl studentService;

    @BeforeEach
    void setUp() {
        // Provide the actual ModelMapper instance for constructor injection
        modelMapper = new ModelMapper();
        studentService = new StudentServiceImpl(studentRepository, modelMapper);
    }

    @Test
    void saveStudent_success() {
        StudentRequestDTO request = new StudentRequestDTO();
        request.setName("Rahul");
        request.setEmail("rahul@gmail.com");
        request.setCourse("Java");

        Student student = new Student("Rahul", "rahul@gmail.com", "Java");
        student.setId(1L);

        when(studentRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        StudentResponseDTO response = studentService.saveStudent(request);
        assertNotNull(response);
        assertEquals("Rahul", response.getName());
        assertEquals("rahul@gmail.com", response.getEmail());
        assertEquals("Java", response.getCourse());
    }
        @Test
        void saveStudent_duplicateEmail_throwsException(){
        StudentRequestDTO request = new StudentRequestDTO();
        request.setName("Rahul");
        request.setEmail("rahul@gmail.com");
        request.setCourse("Java");

        when(studentRepository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, ()-> {
            studentService.saveStudent(request);
        });
    }
    @Test
    void getById_success(){
        StudentRequestDTO requestDTO = new StudentRequestDTO();

        Student student = new Student("Rahul", "rahul@gmail.com", "Java");
        student.setId(1L);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponseDTO responseDTO = studentService.getStudentById(1L);

        assertNotNull(responseDTO);
        assertEquals("Rahul", responseDTO.getName());
        assertEquals("rahul@gmail.com", responseDTO.getEmail());
        assertEquals("Java", responseDTO.getCourse());
    }

    @Test
    void getStudentById_notFound_throwsException(){
        StudentRequestDTO requestDTO = new StudentRequestDTO();

        Student student = new Student("Rahul", "rahul@gmail.com", "Java");
        student.setId(1L);

        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(1L));
    }

    @Test
    void deleteStudent_success(){
        Long studentId = 1L;
        when(studentRepository.existsById(studentId)).thenReturn(true);

        studentService.deleteStudent(studentId);

        verify(studentRepository).deleteById(studentId);
    }

    @Test
    void deleteStudent_notfound_throwsException(){
        Long studentId = 1L;
        when(studentRepository.existsById(studentId)).thenReturn(false);

        assertThrows(StudentNotFoundException.class,()->
                studentService.deleteStudent(studentId));

        verify(studentRepository, never()).deleteById(any());
    }

    @Test
    void updateStudent_success(){
        Long studentId = 1L;

        Student existingStudent = new Student("Rahul", "rahul@gmail.com", "Java");
        existingStudent.setId(studentId);

        StudentRequestDTO requestDTO = new StudentRequestDTO();
        requestDTO.setName("Rahul Updated");
        requestDTO.setEmail("rahul@gmail.com");
        requestDTO.setCourse("Spring");

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(existingStudent));
        when(studentRepository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));

        StudentResponseDTO responseDTO = studentService.updateStudent(studentId, requestDTO);

        assertNotNull(responseDTO);
        assertEquals("Rahul Updated", responseDTO.getName());
        assertEquals("rahul@gmail.com",responseDTO.getEmail());
        assertEquals("Spring", responseDTO.getCourse());


        verify(studentRepository).save(existingStudent);
    }
    @Test

    void updateStudent_emailAlreadyExists_throwsException() {
        Long studentId = 1L;

        // Existing student in DB
        Student existingStudent = new Student("Rahul", "rahul@gmail.com", "Java");
        existingStudent.setId(studentId);

        // New request with changed email
        StudentRequestDTO requestDTO = new StudentRequestDTO();
        requestDTO.setName("Rahul Updated");
        requestDTO.setEmail("newemail@gmail.com"); // changed email
        requestDTO.setCourse("Spring");

        // Mocking repository behavior
        when(studentRepository.findById(studentId))
                .thenReturn(Optional.of(existingStudent));

        when(studentRepository.existsByEmail("newemail@gmail.com"))
                .thenReturn(true);

        // Assert exception
        assertThrows(DuplicateEmailException.class, () ->
                studentService.updateStudent(studentId, requestDTO));

        // Ensure save() is never called
        verify(studentRepository, never()).save(any());
    }
}
