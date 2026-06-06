package com.sms.service;

import java.util.ArrayList;

import com.sms.model.Student;
import com.sms.exception.InvalidStudentException;

public class StudentService {

    private ArrayList<Student> students;

    // Constructor
    public StudentService() {
        students = new ArrayList<>();
    }

    // Add Student
    public void addStudent(Student student) throws InvalidStudentException {

        if (student.getId() <= 0) {
            throw new InvalidStudentException("Student ID must be greater than 0.");
        }

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new InvalidStudentException("Student name cannot be empty.");
        }

        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new InvalidStudentException("Invalid email address.");
        }

        students.add(student);
    }

    // Delete Student by ID
    public boolean deleteStudent(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                students.remove(student);
                return true;
            }
        }

        return false;
    }

    // Search Student by ID
    public Student searchStudent(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update Student
    public boolean updateStudent(int id, String newName, String newEmail)
            throws InvalidStudentException {

        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        if (newName == null || newName.trim().isEmpty()) {
            throw new InvalidStudentException("Student name cannot be empty.");
        }

        if (newEmail == null || !newEmail.contains("@")) {
            throw new InvalidStudentException("Invalid email address.");
        }

        student.setName(newName);
        student.setEmail(newEmail);

        return true;
    }

    // Get All Students
    public ArrayList<Student> getAllStudents() {
        return students;
    }
}