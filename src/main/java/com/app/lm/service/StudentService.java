package com.app.lm.service;

import com.app.lm.dto.StudentReqDto;
import com.app.lm.model.Student;

import java.util.List;

public interface StudentService {

    Student addStudent(StudentReqDto dto);
    Student updateStudent(int id, StudentReqDto dto);
    void deleteStudent(int id);
    List<Student> getAllStudents();
}
