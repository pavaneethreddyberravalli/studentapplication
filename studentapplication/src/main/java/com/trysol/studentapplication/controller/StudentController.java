package com.trysol.studentapplication.controller;

import com.trysol.studentapplication.request.Student;
import com.trysol.studentapplication.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return this.studentService.createStudent(student);
    }
//        @PostMapping
//        public ResponseEntity  createStudent( @RequestBody Student student){
//        return new ResponseEntity(this.studentService .createStudent(student), HttpStatus.CREATED);
//    }
//        @GetMapping
//        public List<Student> getStudents(){
//        return this.studentService.getStudents();
//    }

    @GetMapping("students")
    public String test(){
        return "students";
    }
}