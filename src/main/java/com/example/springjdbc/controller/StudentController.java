package com.example.springjdbc.controller;

import com.example.springjdbc.model.Student;
import com.example.springjdbc.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public String add(@RequestBody Student student) {
        service.addStudent(student);
        return "Student Added";
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable int id) {
        return service.getStudentById(id);
    }
    @GetMapping("/test")
    public String test() {
        return "OK";
    }

    @PutMapping
    public String update(@RequestBody Student student) {
        service.updateStudent(student);
        return "Updated";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.deleteStudent(id);
        return "Deleted";
    }
}