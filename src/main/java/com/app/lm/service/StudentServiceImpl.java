package com.app.lm.service;

import com.app.lm.Enums.Status;
import com.app.lm.dto.StudentReqDto;
import com.app.lm.model.Card;
import com.app.lm.model.Student;
import com.app.lm.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(StudentReqDto dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setDepartment(dto.getDepartment());
        student.setMoNo(dto.getMoNo());

        Card card = new Card();
        card.setStatus(Status.ACTIVE);
        card.setStudent(student);

        student.setCard(card);

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(int id, StudentReqDto dto) {
        Student student = studentRepository.findById(id).orElseThrow();

        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setDepartment(dto.getDepartment());
        student.setMoNo(dto.getMoNo());

        // card auto-updated via @UpdateTimestamp
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
