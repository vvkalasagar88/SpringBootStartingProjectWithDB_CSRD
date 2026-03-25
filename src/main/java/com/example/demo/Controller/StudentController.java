package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ApiResponse.ApiResponse;
import com.example.demo.DTO.StudentDTO;
import com.example.demo.models.Student;
import com.example.demo.repo.StudentRepo;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
    private StudentService service;

	@GetMapping
	public ApiResponse<List<StudentDTO>> getAll()
	{
		List<StudentDTO> list = service.getAll();
		return new ApiResponse<List<StudentDTO>>("SUCCESS", "Students list", list);
	}
	
	@PostMapping
	public ApiResponse<StudentDTO> add(@RequestBody StudentDTO s)
	{		
		StudentDTO saved = service.save(s);
	    return new ApiResponse<StudentDTO>("SUCCESS", "Student created", saved);
	}
	
	@GetMapping("/{id}")
	public ApiResponse<StudentDTO> getById(@PathVariable int id) {
		StudentDTO dto = service.getById(id);
		return new ApiResponse<StudentDTO>("SUCCESS", "Student fetched", dto);
	}
	
	@DeleteMapping("/{id}")
	public ApiResponse<String> delete(@PathVariable int id) {		
		service.delete(id);
		return new ApiResponse<>("SUCCESS", "Student deleted", null);
	}
	
}
