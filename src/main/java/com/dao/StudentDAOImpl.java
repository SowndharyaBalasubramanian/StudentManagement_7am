package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.util.DBConnection;

public class StudentDAOImpl implements StudentDAO {
	
	@Override
	public List<Student> getAllStudents(){
		List<Student> list = new ArrayList<>();
		String sql = "Select * from students order by id";
		try (
			Connection con =DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery())
		{
			while(rs.next()) {
				Student s = new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				list.add(s);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		return list;
		
	}
	@Override
	public Student getStudentById(int id) {
		String sql = "Select * from students where id = ?";
		try (
				Connection con =DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql))
		{
			ps.setInt(1, id);
			
			try(ResultSet rs = ps.executeQuery()){
				if(rs.next()) {
					return new Student(
							rs.getInt("id"),
							rs.getString("name"),
							rs.getString("email")
							);
				}
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		return null;
	}
	@Override
	public boolean addStudent(Student stu) {
		String sql = "Insert into students (name, email) values (?,?)";
		
		try (
				Connection con =DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql))
		{
				ps.setString(1,stu.getName());
				ps.setString(2,stu.getEmail());
				
				return ps.executeUpdate()> 0;
				
			}catch(Exception e) {
				System.out.println(e);
			}
		return false;
	}
	
	@Override
	public boolean updateStudent(Student stu) {
		String sql = "update students set name = ? email = ? where id = ?";
		
		try (
				Connection con =DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql))
		{
				ps.setString(1,stu.getName());
				ps.setString(2,stu.getEmail());
				ps.setInt(3, stu.getId());
				
				return ps.executeUpdate()> 0;
				
			}catch(Exception e) {
				System.out.println(e);
			}
		return false;
	}
	
	@Override
	public boolean deleteStudent(int id) {
		String sql = "delete from students where id = ?";
		
		try (
				Connection con =DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql))
		{
			ps.setInt(1, id);
				
				return ps.executeUpdate()> 0;
				
			}catch(Exception e) {
				System.out.println(e);
			}
		return false;
	}

}



//