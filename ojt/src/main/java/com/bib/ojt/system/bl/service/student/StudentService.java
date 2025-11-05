package com.bib.ojt.system.bl.service.student;

import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {

    void doAddStudent(StudentForm studentForm);

    List<StudentForm> doGetStduentList();

    Page<StudentForm> doGetStudentsWithPagination(int page, int size, String sortField, String sortDir);

    StudentForm findById(Integer id);

    void doUpdateStudent(StudentForm studentForm);

    void doDeleteStudent(Integer id);

    long getTotalStudents();
}
