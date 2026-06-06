package com.sms.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.sms.exception.InvalidStudentException;
import com.sms.model.Student;
import com.sms.service.StudentService;

public class StudentServiceTest {

    @Test
    public void testAddStudent()
            throws InvalidStudentException {

        StudentService service =
                new StudentService();

        Student student =
                new Student(
                        1,
                        "Ali",
                        "ali@gmail.com");

        service.addStudent(student);

        assertEquals(
                1,
                service.getAllStudents().size());
    }

    @Test
    public void testSearchStudent()
            throws InvalidStudentException {

        StudentService service =
                new StudentService();

        Student student =
                new Student(
                        1,
                        "Ali",
                        "ali@gmail.com");

        service.addStudent(student);

        Student result =
                service.searchStudent(1);

        assertNotNull(result);

        assertEquals(
                "Ali",
                result.getName());
    }

    @Test
    public void testDeleteStudent()
            throws InvalidStudentException {

        StudentService service =
                new StudentService();

        Student student =
                new Student(
                        1,
                        "Ali",
                        "ali@gmail.com");

        service.addStudent(student);

        boolean deleted =
                service.deleteStudent(1);

        assertTrue(deleted);
    }

    @Test
    public void testUpdateStudent()
            throws InvalidStudentException {

        StudentService service =
                new StudentService();

        Student student =
                new Student(
                        1,
                        "Ali",
                        "ali@gmail.com");

        service.addStudent(student);

        boolean updated =
                service.updateStudent(
                        1,
                        "Ahmed",
                        "ahmed@gmail.com");

        assertTrue(updated);

        Student result =
                service.searchStudent(1);

        assertEquals(
                "Ahmed",
                result.getName());
    }
}