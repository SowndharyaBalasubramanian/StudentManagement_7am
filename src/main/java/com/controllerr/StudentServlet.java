package com.controllerr;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.model.Student;

public class StudentServlet extends HttpServlet {
	
	private StudentDAO studentDAO;
	
	public void init() {
		studentDAO = new StudentDAO();
		
	}
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res )throws ServletException,IOException  {
		
		String action = req.getServletPath();
		
		try {
			switch(action) {
			case "/new" :
			showNewForm(req,res);
			break;
			
			case "/insert" :
				insertStudent(req,res);
				break;
				
			case "/list" :
				listStudents(req,res);
				break;
				
			default:
				res.sendRedirect("index.jsp");
			}
		}catch(Exception e) {
			throw new ServletException(e);
		}
		
	}
	
	private void showNewForm(HttpServletRequest req, HttpServletResponse res )throws ServletException,IOException   {
		RequestDispatcher dispatcher = req.getRequestDispatcher("addStudent.jsp");
		dispatcher.forward(req, res);
	}
	
	private void insertStudent(HttpServletRequest req, HttpServletResponse res )throws ServletException,IOException   {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		Student newStudent = new Student(name, email);
		studentDAO.insertStudent(newStudent);
		res.sendRedirect("list");
	}
	
private void listStudents(HttpServletRequest req, HttpServletResponse res )throws ServletException,IOException   {
		
	
		List<Student> students = StudentDAO.selectAllStudents();

	
	
	
}
