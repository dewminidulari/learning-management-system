package com.lms.courseservice.service;


import com.lms.courseservice.entity.Course;
import com.lms.courseservice.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;


    public Course createCourse(Course course) {
        course.setPublished(false);
        course.setEnrollmentCount(0);
        return courseRepository.save(course);
    }


    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }


    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }


    public Course updateCourse(Long id, Course courseDetails) {
        Course course = getCourseById(id);
        course.setTitle(courseDetails.getTitle());
        course.setDescription(courseDetails.getDescription());
        course.setCategory(courseDetails.getCategory());
        course.setLevel(courseDetails.getLevel());
        course.setDuration(courseDetails.getDuration());
        return courseRepository.save(course);
    }


    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }


    public Course publishCourse(Long id) {
        Course course = getCourseById(id);
        course.setPublished(true);
        return courseRepository.save(course);
    }


    public List<Course> getCoursesByInstructor(Long instructorId) {
        return courseRepository.findByInstructorId(instructorId);
    }


    public List<Course> getPublishedCourses() {
        return courseRepository.findByPublishedTrue();
    }


    public List<Course> searchCourses(String keyword) {
        return courseRepository.findByTitleContainingIgnoreCase(keyword);
    }


    public Course incrementEnrollment(Long courseId) {
        Course course = getCourseById(courseId);
        course.setEnrollmentCount(course.getEnrollmentCount() + 1);
        return courseRepository.save(course);
    }
}
