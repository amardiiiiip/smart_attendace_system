package smartattendance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import smartattendance.entity.Student;
import smartattendance.repository.StudentRepository;

@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {

        return studentRepository.save(student);
    }
}