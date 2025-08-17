package com.vinayrest.SpringRest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinayrest.SpringRest.dao.CourseDao;
import com.vinayrest.SpringRest.entities.Course;

@Service
public class CourseServiceImpl implements CourseService {
	
	@Autowired
	private CourseDao coursedao;
	
	//List<Course> list;
	public CourseServiceImpl() {
		
//		list=new ArrayList<>();
//		list.add(new Course(142, "Core Java Course","this course containt basic of java"));
//		list.add(new Course(143, "Spring Boot Course","creating rest api using spring boot"));
//		list.add(new Course(144, "Micro Service Course","creating rest api"));
//		list.add(new Course(145, "MySQL Course","creating a table"));
//		list.add(new Course(146, "Angular Course","creating server side application"));
		
		
	}

	@Override
	public List<Course> getCourses() {
		return coursedao.findAll();
	}

	@Override
	public Course getCourse(long courseId) {
		
//		Course c =null;
//		for(Course course:list)
//		{
//			if(course.getId()==courseId)
//			{
//				c=course;
//				break;
//			}
//		}
		return coursedao.getOne(courseId);
	}

	@Override
	public Course addCourse(Course course) {
		//list.add(course);
		coursedao.save(course);
		return course;
	}

	@Override
	public Course updateCourse(Course course) {
//		
//		list.forEach(e ->{
//			if (e.getId() == course.getId()) {
//				e.setTitle(course.getTitle());
//				e.setDescription(course.getDescription());
//			}
//		});
		
		
		coursedao.save(course);
		return course;
	}

	@Override
	public void deleteCourse(long parseLong) {
//		list=this.list.stream().filter(e  -> e.getId()!=parseLong).collect(Collectors.toList());
		Course entity = coursedao.getOne(parseLong);
		coursedao.delete(entity);
		
	}

}
