package com.example.service.impl;

import com.example.DTO.CourseDTO;
import com.example.Repository.CourseRepository;
import com.example.Repository.CourseRepository;
import com.example.entity.Course;
import com.example.entity.Course;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.CourseMapper;
import com.example.service.CourseService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;


    @Override
    public CourseDTO createCourse(CourseDTO courseDTO) {
        Course course = CourseMapper.maptoCourse(courseDTO);
        Course savedCourse = courseRepository.save(course);
        return CourseMapper.maptoCourseDTO(savedCourse);
    }

    @Override
    public CourseDTO getCourseById(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course is not exist with the given id" + courseId));
        return CourseMapper.maptoCourseDTO(course);
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream().map((course) -> CourseMapper.maptoCourseDTO(course))
                .collect(Collectors.toList());
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course is not exist with the given id" + id));
        course.setCourseName(courseDTO.getCourseName());
        Course updatedCourse = courseRepository.save(course);

        return CourseMapper.maptoCourseDTO(updatedCourse);
    }

    @Override
    public void deleteCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course is not exist with the given id" + courseId));
        courseRepository.deleteById(courseId);

    }
}
