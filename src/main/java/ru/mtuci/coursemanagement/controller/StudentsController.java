package ru.mtuci.coursemanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentsController {

    @GetMapping("/students")
    public String listStudents() {
        return "students";
    }
}