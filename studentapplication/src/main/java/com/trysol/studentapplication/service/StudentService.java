package com.trysol.studentapplication.service;

import com.trysol.studentapplication.request.Student;

import java.util.List;

public interface StudentService {

     Student createStudent(Student student);
     List<Student> getStudents();
    }

