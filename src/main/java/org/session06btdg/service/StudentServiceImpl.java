package org.session06btdg.service;

import lombok.RequiredArgsConstructor;

import org.session06btdg.entity.Student;
import org.session06btdg.exception.ResourceNotFoundException;
import org.session06btdg.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class StudentServiceImpl
        implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay sinh vien"
                        )
                );
    }

    @Override
    public Student createStudent(Student student) {

        student.setId(null);

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id,
                                 Student student) {

        Student oldStudent = getStudentById(id);

        oldStudent.setFullName(student.getFullName());
        oldStudent.setEmail(student.getEmail());
        oldStudent.setGpa(student.getGpa());

        return studentRepository.save(oldStudent);
    }

    @Override
    public Student patchStudent(
            Long id,
            Map<String, Object> updates
    ) {

        Student student = getStudentById(id);

        if (updates.containsKey("fullName")) {
            student.setFullName(
                    updates.get("fullName").toString()
            );
        }

        if (updates.containsKey("email")) {
            student.setEmail(
                    updates.get("email").toString()
            );
        }

        if (updates.containsKey("gpa")) {
            student.setGpa(
                    Double.parseDouble(
                            updates.get("gpa").toString()
                    )
            );
        }

        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);
    }
}
