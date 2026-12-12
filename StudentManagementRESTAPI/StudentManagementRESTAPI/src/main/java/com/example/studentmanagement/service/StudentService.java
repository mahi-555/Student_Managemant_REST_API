package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    // In-memory storage as permitted by the assignment.
    private final List<Student> students = new ArrayList<>();

    public synchronized Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public synchronized List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public synchronized Optional<Student> getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public synchronized Optional<Student> updateStudent(Long id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                updatedStudent.setId(id);
                students.set(i, updatedStudent);
                return Optional.of(updatedStudent);
            }
        }
        return Optional.empty();
    }

    public synchronized boolean deleteStudent(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }

    public synchronized boolean studentExists(Long id) {
        return students.stream().anyMatch(student -> student.getId().equals(id));
    }
}
