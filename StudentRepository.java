package smartattendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import smartattendance.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Student findByRollNumber(String rollNumber);
}