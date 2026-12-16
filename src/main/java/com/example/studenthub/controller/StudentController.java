
package com.example.studenthub.controller;

import com.example.studenthub.entity.Student;
import com.example.studenthub.repository.StudentRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // CREATE - Add Student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // READ - Get All Students
    @GetMapping
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // UPDATE - Update Student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Integer id,
            @RequestBody Student student) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        existingStudent.setName(student.getName());

        return repository.save(existingStudent);
    }

    // DELETE - Delete Student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Student not found");
        }

        repository.deleteById(id);

        return "Student deleted successfully";
    }
}
