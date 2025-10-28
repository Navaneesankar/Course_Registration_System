package com.example.Course_Registration_System.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity  // At the run time this objects all are converted into tables by using ORM
public class Course {
    @Id
    private String courseId;
    private String courseName;
    private String trainer;
    private int duration;

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
