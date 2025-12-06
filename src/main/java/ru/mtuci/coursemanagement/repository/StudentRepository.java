package ru.mtuci.coursemanagement.repository;

import org.springframework.data.repository.CrudRepository;
import ru.mtuci.coursemanagement.model.Student;

public interface StudentRepository extends CrudRepository<Student, Long> {
}