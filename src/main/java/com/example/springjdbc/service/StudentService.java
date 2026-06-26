package com.example.springjdbc.service;

import com.example.springjdbc.model.Student;
import com.example.springjdbc.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public void addStudent(Student student) {
        repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id);
    }

    public void updateStudent(Student student) {
        repo.update(student);
    }

    public void deleteStudent(int id) {
        repo.delete(id);
    }
}