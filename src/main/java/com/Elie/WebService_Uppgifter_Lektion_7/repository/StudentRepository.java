package com.elie.webservice_Uppgifter_Lektion_7.repository;

import com.elie.webservice_Uppgifter_Lektion_7.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByFirstName(String firstName);

    Optional<Student> findStudentById(Long id);

    boolean existsByEmail(String email);
}
