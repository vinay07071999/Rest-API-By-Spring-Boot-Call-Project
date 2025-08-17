package com.vinayrest.SpringRest.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinayrest.SpringRest.entities.Course;

public interface CourseDao extends JpaRepository<Course, Long> {

}
