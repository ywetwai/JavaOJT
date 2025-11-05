package com.bib.ojt.system.web.controller.student;

import com.bib.ojt.system.bl.service.student.StudentService;
import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Show add student form
    @GetMapping("/add")
    public ModelAndView getStudentRegistrationForm() {
        ModelAndView mv = new ModelAndView("student/addStudent");
        mv.addObject("studentForm", new StudentForm());
        return mv;
    }

    // Handle add form submit
    @PostMapping("/submit")
    public ModelAndView addStudent(@ModelAttribute("studentForm") StudentForm studentForm) {
        studentService.doAddStudent(studentForm);
        return new ModelAndView("redirect:/students");
    }

    // List all students (with pagination + sorting)
    @GetMapping("/students")
    public ModelAndView getStudentList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "studentId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Page<StudentForm> studentPage = studentService.doGetStudentsWithPagination(page, size, sortField, sortDir);
        List<StudentForm> studentList = studentPage.getContent();

        ModelAndView mv = new ModelAndView("student/studentList");
        mv.addObject("studentList", studentList);
        mv.addObject("currentPage", page);
        mv.addObject("totalPages", studentPage.getTotalPages());
        mv.addObject("totalStudents", studentPage.getTotalElements());
        mv.addObject("sortField", sortField);
        mv.addObject("sortDir", sortDir);
        mv.addObject("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        return mv;
    }

    // Show edit form
    @GetMapping("/students/edit/{id}")
    public ModelAndView showEditForm(@PathVariable("id") Integer id) {
        StudentForm studentForm = studentService.findById(id);
        ModelAndView mv = new ModelAndView("student/edit");
        mv.addObject("studentForm", studentForm);
        return mv;
    }

    // Handle update form submit
    @PostMapping("/students/update")
    public ModelAndView updateStudent(@ModelAttribute("studentForm") StudentForm studentForm) {
        studentService.doUpdateStudent(studentForm);
        return new ModelAndView("redirect:/students");
    }

    // Delete student
    @GetMapping("/students/delete/{id}")
    public ModelAndView deleteStudent(@PathVariable("id") Integer id) {
        studentService.doDeleteStudent(id);
        return new ModelAndView("redirect:/students");
    }
}
