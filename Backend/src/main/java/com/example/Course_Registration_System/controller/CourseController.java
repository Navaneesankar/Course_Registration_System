package com.example.Course_Registration_System.controller;

import com.example.Course_Registration_System.model.Course;
import com.example.Course_Registration_System.model.CourseRegistry;
import com.example.Course_Registration_System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class CourseController {
    @Autowired
    CourseService courseService;
    @GetMapping("courses")
    public List<Course> availableCourses(){
       return courseService.availableCourses();
    }
    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents(){
        return courseService.enrolledStudents();
    }
    @PostMapping("/courses/register")
    public String register(@RequestParam("name") String name,
                           @RequestParam("emailId") String emailId,
                           @RequestParam("courseName")String courseName){
         courseService.register(name,emailId,courseName);
        return "Congratulations "+name+" Enrollement Successfull for "+courseName;
    }
}
