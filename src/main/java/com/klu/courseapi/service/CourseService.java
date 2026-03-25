package com.klu.courseapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.courseapi.model.Course;

@Service
public class CourseService {

    private List<Course> courseList = new ArrayList<>();

    // CREATE
    public Course addCourse(Course course) {
        courseList.add(course);
        return course;
    }

    // READ ALL
    public List<Course> getAllCourses() {
        return courseList;
    }

    // READ BY ID
    public Optional<Course> getCourseById(int id) {
        return courseList.stream()
                .filter(c -> c.getCourseId() == id)
                .findFirst();
    }

    // UPDATE
    public Optional<Course> updateCourse(int id, Course updatedCourse) {
        Optional<Course> existing = getCourseById(id);

        if (existing.isPresent()) {
            Course c = existing.get();
            c.setTitle(updatedCourse.getTitle());
            c.setDuration(updatedCourse.getDuration());
            c.setFee(updatedCourse.getFee());
            return Optional.of(c);
        }
        return Optional.empty();
    }

    // DELETE
    public boolean deleteCourse(int id) {
        return courseList.removeIf(c -> c.getCourseId() == id);
    }

    // SEARCH BY TITLE
    public List<Course> searchByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (Course c : courseList) {
            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }
}