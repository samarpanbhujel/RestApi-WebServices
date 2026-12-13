package com.samarpan.demorest2;

import java.util.List;

import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("students")
public class StudentResource {
	StudentRepository repo=new StudentRepository();
	@GET
	@Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
	public List<Student> getStudents() {
		System.out.println("getStudents called...");
		System.out.println(repo.getStudents());
		
		return repo.getStudents();
	}
	
	@GET
	@Path("student/{id}")
	@Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
	public Student getStudent(@PathParam("id") int id) {
		System.out.println(repo.getStudent(id));
		return repo.getStudent(id);
	}
	
	@POST
	@Path("student")
	@Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public Student createStudent(Student s1) {
		System.out.println("createStudent called...");
		repo.create(s1);
		return s1;
	}
	
	@PUT
	@Path("student")
	@Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
	public Student updateStudent(Student s1) {
		System.out.println("createStudent called...");
		if(repo.getStudent(s1.getId()).getId()==0) {
			repo.create(s1);	
		}
		else {
			repo.update(s1);			
		}
		return s1;
	}
	
	@DELETE
	@Path("student/{id}")
	public Student deleteStudent(@PathParam("id") int id) {
		Student s1=repo.getStudent(id);
		if(s1.getId()!=0) {
			repo.delete(id);
		}
		return s1;
	}
	
}
