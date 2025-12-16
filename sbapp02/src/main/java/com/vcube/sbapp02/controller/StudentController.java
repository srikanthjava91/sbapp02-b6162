package com.vcube.sbapp02.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.sbapp02.model.Student;
import com.vcube.sbapp02.repo.StudentRepo;

@RestController
@RequestMapping("api/v1")
public class StudentController {

	@Autowired
	StudentRepo studentrepo;

	//http://localhost:9999/api/v1/stList
	@GetMapping("stList")
	List<Student> getStudentList() {
		return studentrepo.findAll();
	}

//	http://localhost:9999/api/v1/getStudent/3
	@GetMapping("getStudent/{sid}")
	Optional<Student> getStudentById(@PathVariable("sid") int sid) {
		return studentrepo.findById(sid);
	}

	//http://localhost:9999/api/v1/getStudentByName/Shiva
	@GetMapping("getStudentByName/{sname}")
	Optional<Student> getStudentByName(@PathVariable("sname") String sname) {
		return studentrepo.findBySname(sname);
	}

	//http://localhost:9999/api/v1/insertStudent
	@PostMapping("insertStudent")
	Student insertStudent(@RequestBody Student student) {
		return studentrepo.save(student);
	}

	
	//http://localhost:9999/api/v1/insertStudent
	@PostMapping("updateStudent/{sid}")
	Student updateStudent(@RequestBody Student student, @PathVariable("sid") int sid) {
		Student existingStudent = studentrepo.findById(sid)
				.orElseThrow(() -> new RuntimeException("Student not found with id: " + sid));

		existingStudent.setAge(student.getAge());
		existingStudent.setCity(student.getCity());
		existingStudent.setMobile(student.getMobile());
		existingStudent.setBranch(student.getBranch());
		existingStudent.setSname(student.getSname());

		return studentrepo.save(existingStudent);
	}

	
	//http://localhost:9999/api/v1/patchWork/3
	@PatchMapping("patchWork/{sid}")
	Student patchStudentInfo(@RequestBody Student student, @PathVariable("sid") int sid) {
		Student existingStudent = studentrepo.findById(sid)
				.orElseThrow(() -> new RuntimeException("Student not found with id: " + sid));
		existingStudent.setCity(student.getCity());
		return studentrepo.save(existingStudent);
	}

	//http://localhost:9999/api/v1/deleteStudent/1
	@DeleteMapping("deleteStudent/{sid}")
	String deleteStudent(@PathVariable("sid") int sid) {
		studentrepo.deleteById(sid);
		return "Student details has been removed succesfully based on id" + sid;
	}

}
