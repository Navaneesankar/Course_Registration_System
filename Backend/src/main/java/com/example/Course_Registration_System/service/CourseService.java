package com.example.Course_Registration_System.service;


import com.example.Course_Registration_System.model.Course;
import com.example.Course_Registration_System.model.CourseRegistry;
import com.example.Course_Registration_System.repository.CourseRegsitryRepo;
import com.example.Course_Registration_System.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
@Autowired
CourseRepository courseRepository;
@Autowired
CourseRegsitryRepo courseRegsitryRepo;
   public List<Course> availableCourses() {
       return courseRepository.findAll();
  }

    public List<CourseRegistry> enrolledStudents() {
       return courseRegsitryRepo.findAll();
    }

    public void register(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry=new CourseRegistry(name,emailId,courseName);
        courseRegsitryRepo.save(courseRegistry);
    }
}
