package com.bib.ojt.system.web.controller.student;

import com.bib.ojt.system.bl.service.student.StudentService;
import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
//@RestController
public class StudentController {

    //DI
    @Autowired
    StudentService studentService;

    @GetMapping("/add")
    public ModelAndView getStudentRegistrationForm() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("student/addStudent"); //TODO 1
        modelAndView.addObject("studentForm", new StudentForm());//Form backing object 2
        return modelAndView;
    }

    @PostMapping(value = "/submit")
    public ModelAndView addStudent(@ModelAttribute("studentForm") StudentForm studentForm) {
        this.studentService.doAddStudent(studentForm);
        System.out.println("Form submitted...");
        return new ModelAndView("redirect:/students"); //
    }


    @GetMapping("/students")
    public ModelAndView getStudentList(){
        ModelAndView modelAndView = new ModelAndView("student/studentList");

        List<StudentForm> studentList = this.studentService.doGetStduentList();

        modelAndView.addObject("studentList", studentList);
        return modelAndView;
    }


    @GetMapping("/edit/{id}")
    public ModelAndView editStudent(@PathVariable("id") Integer id) {
        ModelAndView modelAndView = new ModelAndView("student/editStudent");
        StudentForm studentForm = this.studentService.doGetStudentById(id);
        modelAndView.addObject("studentForm", studentForm);
        return modelAndView;
    }

    @PostMapping("/update")
    public ModelAndView updateStudent(@ModelAttribute("studentForm") StudentForm studentForm) {
        this.studentService.doUpdateStudent(studentForm);
        return new ModelAndView("redirect:/students");
    }

    @GetMapping("/delete/{id}")
    public ModelAndView deleteStudent(@PathVariable("id") Integer id) {
        this.studentService.doDeleteStudent(id);
        return new ModelAndView("redirect:/students");
    }







}
