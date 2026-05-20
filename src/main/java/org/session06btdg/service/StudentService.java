package org.session06btdg.service;

import org.session06btdg.entity.Student;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student createStudent(Student student);

    Student updateStudent(Long id, Student student);

    Student patchStudent(Long id,
                         Map<String, Object> updates);

    void deleteStudent(Long id);
}
