package com.elie.webservice_Uppgifter_Lektion_7.controller;

import com.elie.webservice_Uppgifter_Lektion_7.dto.StudentRequest;
import com.elie.webservice_Uppgifter_Lektion_7.dto.StudentResponse;
import com.elie.webservice_Uppgifter_Lektion_7.model.Student;
import com.elie.webservice_Uppgifter_Lektion_7.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) { this.studentService = studentService; }

    @GetMapping("/getallstudents")
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        List<Student> list = studentService.getAllStudents();
        if (list.isEmpty()) return ResponseEntity.noContent().build();

        List<StudentResponse> resp = new ArrayList<>();
        for (Student s : list) resp.add(new StudentResponse(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail()));
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/getstudentbyname/{name}")
    public ResponseEntity<List<StudentResponse>> getStudentByName(@PathVariable String name) {
        List<Student> list = studentService.getStudentByName(name);
        if (list.isEmpty()) return ResponseEntity.noContent().build();

        List<StudentResponse> resp = new ArrayList<>();
        for (Student s : list) resp.add(new StudentResponse(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail()));
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/getstudentbyid/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student
                .map(s -> ResponseEntity.ok(new StudentResponse(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail())))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/addstudent")
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentRequest request) {
        try {
            Student student = new Student(request.firstName(), request.lastName(), request.email());
            Student saved = studentService.addStudent(student);
            StudentResponse response = new StudentResponse(saved.getId(), saved.getFirstName(), saved.getLastName(), saved.getEmail());
            return ResponseEntity.status(201).body(response);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(409).body(ex.getMessage());
        }
    }

    @DeleteMapping("/deletestudentby/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        boolean wasDeleted = studentService.deleteStudentById(id);
        if (wasDeleted) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
