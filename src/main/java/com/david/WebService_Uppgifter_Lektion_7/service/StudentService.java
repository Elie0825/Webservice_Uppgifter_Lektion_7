package com.david.WebService_Uppgifter_Lektion_7.service;
import com.david.WebService_Uppgifter_Lektion_7.model.Student;
import com.david.WebService_Uppgifter_Lektion_7.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    public List<Student> getStudentByName(String name) {

        return studentRepository.findByName(name);
    }

    public Optional<Student> getStudentById(Long id) {

        return studentRepository.findById(id);
    }

    public Student addStudent(Student student) {

        return studentRepository.save(student);
    }

    public boolean deleteStudentById(Long id) {

        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        }
        return false;
    }
}
