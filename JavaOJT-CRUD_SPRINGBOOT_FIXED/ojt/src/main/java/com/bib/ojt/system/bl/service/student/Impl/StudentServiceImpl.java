package com.bib.ojt.system.bl.service.student.Impl;

import com.bib.ojt.system.bl.service.student.StudentService;
import com.bib.ojt.system.persistence.dao.student.StudentRepository;
import com.bib.ojt.system.persistence.entity.Student;
import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public void doAddStudent(StudentForm studentForm) {
        Student student = new Student(studentForm);
        student.setCreatedAt(new Date());
        studentRepository.save(student);
    }

    @Override
    public List<StudentForm> doGetStduentList() {
        List<Student> students = studentRepository.findAll();
        List<StudentForm> studentForms = new ArrayList<>();
        for(Student student : students) {
            studentForms.add(new StudentForm(student));
        }
        return studentForms;
    }

    @Override
    public StudentForm doGetStudentById(Integer id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.map(StudentForm::new).orElse(null);
    }

    @Override
    public void doUpdateStudent(StudentForm studentForm) {
        Optional<Student> optionalStudent = studentRepository.findById(studentForm.getStudentId());
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(studentForm.getName());
            student.setEmail(studentForm.getEmail());
            student.setAge(studentForm.getAge());
            student.setGender(studentForm.getGender());
            student.setAddress(studentForm.getAddress());
            student.setUpdatedAt(new Date());
            studentRepository.save(student);
        }
    }

    @Override
    public void doDeleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

}
