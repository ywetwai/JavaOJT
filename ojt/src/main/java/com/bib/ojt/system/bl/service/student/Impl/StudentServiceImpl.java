package com.bib.ojt.system.bl.service.student.Impl;

import com.bib.ojt.system.bl.service.email.EmailService;
import com.bib.ojt.system.bl.service.student.StudentService;
import com.bib.ojt.system.persistence.dao.student.StudentRepository;
import com.bib.ojt.system.persistence.entity.Student;
import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private EmailService emailService;


    @Override
    public void doAddStudent(StudentForm studentForm) {
        Student student = new Student(studentForm);
        student.setCreatedAt(new Date());
        studentRepository.save(student);
        emailService.sendSimpleMail(
                studentForm.getEmail(),
                "Student Registration Successful",
                "Hi " + studentForm.getName() + ",\n\nYour registration was successful!"
        );
    }


    @Override
    public List<StudentForm> doGetStduentList() {
        List<Student> students = studentRepository.findAll();
        List<StudentForm> studentForms = new ArrayList<>();
        for (Student s : students) {
            studentForms.add(new StudentForm(s));
        }
        return studentForms;
    }


    @Override
    public Page<StudentForm> doGetStudentsWithPagination(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();

        Pageable pageable = PageRequest.of(page - 1, size, sort);
        Page<Student> studentPage = studentRepository.findAll(pageable);

        List<StudentForm> studentForms = new ArrayList<>();
        for (Student s : studentPage.getContent()) {
            studentForms.add(new StudentForm(s));
        }

        return new PageImpl<>(studentForms, pageable, studentPage.getTotalElements());
    }


    @Override
    public StudentForm findById(Integer id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return new StudentForm(student);
    }


    @Override
    public void doUpdateStudent(StudentForm studentForm) {
        Student student = studentRepository.findById(studentForm.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(studentForm.getName());
        student.setEmail(studentForm.getEmail());
        student.setAge(studentForm.getAge());
        student.setGender(studentForm.getGender());
        student.setAddress(studentForm.getAddress());
        student.setUpdatedAt(new Date());

        studentRepository.save(student);
    }


    @Override
    public void doDeleteStudent(Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found for delete");
        }
        studentRepository.deleteById(id);
    }


    @Override
    public long getTotalStudents() {
        return studentRepository.count();
    }
}
