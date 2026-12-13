package com.samarpan.demorest2;

import java.sql.*;
import java.util.*;

public class StudentRepository {
	Connection con;
	
	public StudentRepository() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/Students";
			String user="root";
			String pass="";
			con=DriverManager.getConnection(url,user,pass);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		
	}
	public List<Student> getStudents() {
		List<Student> students=new ArrayList<>();
		String sql= "SELECT * FROM student_table";
		try {
			Statement st=con.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				Student s1=new Student();
				s1.setId(rs.getInt(1));
				s1.setName(rs.getString(2));
				s1.setAge(rs.getInt(3));
				students.add(s1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		
		return students;
	}
	public Student getStudent(int id) {
		String sql= "SELECT * FROM student_table WHERE id = "+id;
		Student s1=new Student();
		try {
			Statement st=con.createStatement();
			ResultSet rs = st.executeQuery(sql);
			if (rs.next()) {
				
				s1.setId(rs.getInt(1));
				s1.setName(rs.getString(2));
				s1.setAge(rs.getInt(3));
			}
				
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return s1;
		}
		
	public void create(Student s1) {
		String sql="INSERT INTO student_table VALUES(?,?,?)";
		try {
			PreparedStatement st=con.prepareStatement(sql);
			st.setInt(1,s1.getId());
			st.setString(2, s1.getName());
			st.setInt(3,s1.getAge());
			st.executeUpdate();		
		} catch (SQLException e) {
			e.printStackTrace();
		} 
	}
	
	public void update(Student s1) {
		String sql="UPDATE student_table set name=? , age=? WHERE id=?";
		try {
			PreparedStatement st=con.prepareStatement(sql);
			st.setString(1, s1.getName());
			st.setInt(2,s1.getAge());
			st.setInt(3,s1.getId());
			st.executeUpdate();		
		} catch (SQLException e) {
			e.printStackTrace();
		} 
	}
	
	public void delete(int id) {
		String sql="DELETE FROM student_table WHERE id=?";
		try {
			PreparedStatement st=con.prepareStatement(sql);
			st.setInt(1,id);
			st.executeUpdate();		
		} catch (SQLException e) {
			e.printStackTrace();
		} 
	}
	
}
