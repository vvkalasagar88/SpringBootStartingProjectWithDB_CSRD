package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.StudentDTO;
import com.example.demo.models.Student;

public interface StudentService {
	StudentDTO save(StudentDTO student);
	List<StudentDTO> getAll();
	StudentDTO getById(int id);
	String delete(int id);
	
	

}
