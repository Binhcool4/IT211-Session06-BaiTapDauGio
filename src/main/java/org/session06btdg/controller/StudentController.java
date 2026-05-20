package org.session06btdg.controller;

import org.session06btdg.entity.Student;
import org.session06btdg.service.StudentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")

@RequiredArgsConstructor

public class StudentController {

    private final StudentService studentService;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Student>>
    getAllStudents() {

        return ResponseEntity.ok(
                studentService.getAllStudents()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student>
    getStudentById(@PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id)
        );
    }

    // POST
    @PostMapping
    public ResponseEntity<Student>
    createStudent(
            @RequestBody Student student
    ) {

        Student savedStudent =
                studentService.createStudent(student);

        return new ResponseEntity<>(
                savedStudent,
                HttpStatus.CREATED
        );
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Student>
    updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, student)
        );
    }

    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<Student>
    patchStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        return ResponseEntity.ok(
                studentService.patchStudent(id, updates)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}
