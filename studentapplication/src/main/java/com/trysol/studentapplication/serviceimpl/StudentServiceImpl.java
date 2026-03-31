package com.trysol.studentapplication.serviceimpl;

import com.trysol.studentapplication.request.Student;
import com.trysol.studentapplication.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    List<Student>students=new ArrayList<>();


    @Override
    public Student createStudent(Student student) {
        students.add(student);
        return student;
    }

    @Override
    public List<Student> getStudents() {

        return students;
    }


    {
        Student student = new Student(1, "ram", "hyd");
        Student student2 = new Student(2, "raj", "srpt");
         students.add(student);
         students.add(student2);

    }






}
