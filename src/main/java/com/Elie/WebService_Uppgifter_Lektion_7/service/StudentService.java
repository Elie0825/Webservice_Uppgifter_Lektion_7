package com.elie.webservice_Uppgifter_Lektion_7.service;

import com.elie.webservice_Uppgifter_Lektion_7.model.Student;
import com.elie.webservice_Uppgifter_Lektion_7.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public List<Student> getStudentByName(String name) {
        return repo.findByFirstName(name);
    }

    public Optional<Student> getStudentById(Long id) {
        return repo.findStudentById(id);
    }

    public Student addStudent(Student student) {
        // enkel check för unikt email
        if (student.getEmail() != null && repo.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        return repo.save(student);
    }

    public boolean deleteStudentById(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
