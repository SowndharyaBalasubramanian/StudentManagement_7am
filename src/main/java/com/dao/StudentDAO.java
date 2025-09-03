package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;

public interface StudentDAO {

	List<Student> getAllStudents();
	Student getStudentById(int id);
	boolean addStudent(Student stu);
	boolean updateStudent(Student stu);
	boolean deleteStudent(int id);



	
}
