package com.david.WebService_Uppgifter_Lektion_7.repository;


import com.david.WebService_Uppgifter_Lektion_7.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query ("SELECT s FROM Student s WHERE s.firstName = :name")
    List<Student> findByName(String name);

}
