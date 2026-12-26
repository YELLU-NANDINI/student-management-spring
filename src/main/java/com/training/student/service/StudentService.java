package com.training.student.service;

import java.util.List;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                "Student details are required"
            );
        }

        if (student.getId() <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive"
            );
        }

        if (student.getFullName() == null ||
            student.getFullName().trim().length() < 2) {

            throw new IllegalArgumentException(
                "Student name must contain at least 2 characters"
            );
        }

        if (student.getEmail() == null ||
            !student.getEmail().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            )) {

            throw new IllegalArgumentException(
                "Invalid email address"
            );
        }

        if (student.getCourse() == null ||
            student.getCourse().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Course is required"
            );
        }

        if (student.getAge() < 16 || student.getAge() > 100) {

            throw new IllegalArgumentException(
                "Age must be between 16 and 100"
            );
        }
    }

    public void registerStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()) != null) {

            throw new IllegalArgumentException(
                "Student ID already exists"
            );
        }

        boolean emailExists = repository.findAll()
            .stream()
            .anyMatch(existing ->
                existing.getEmail().equalsIgnoreCase(student.getEmail())
            );

        if (emailExists) {

            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        repository.save(student);

        System.out.println("Student added successfully!");
    }

    public void displayStudents() {

        List<Student> students = repository.findAll();

        if (students.isEmpty()) {

            System.out.println("No students found.");

            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void searchStudent(int id) {

        Student student = repository.findById(id);

        if (student == null) {

            System.out.println("Student not found.");

        } else {

            System.out.println(student);
        }
    }

    public void updateStudent(Student student) {

        validateStudent(student);

        Student existingStudent =
            repository.findById(student.getId());

        if (existingStudent == null) {

            System.out.println("Student not found.");

            return;
        }

        boolean emailExists = repository.findAll()
            .stream()
            .anyMatch(existing ->
                existing.getId() != student.getId() &&
                existing.getEmail().equalsIgnoreCase(student.getEmail())
            );

        if (emailExists) {

            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        if (repository.update(student)) {

            System.out.println("Student updated successfully!");

        } else {

            System.out.println("Student not found.");
        }
    }

    public void deleteStudent(int id) {

        if (repository.deleteById(id)) {

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found.");
        }
    }
}