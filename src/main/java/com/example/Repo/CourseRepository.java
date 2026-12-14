package com.example.Repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entity.Course;

public interface CourseRepository  extends JpaRepository<Course ,Serializable>{

}
