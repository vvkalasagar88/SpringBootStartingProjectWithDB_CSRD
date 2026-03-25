package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.StudentDTO;
import com.example.demo.models.Student;
import com.example.demo.repo.StudentRepo;
import com.example.demo.service.StudentService;
@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
    private StudentRepo repo;

	public StudentDTO save(StudentDTO s) {
		Student student = mapToEntity(s);
		Student saved = repo.save(student);
		return mapToDto(saved);
	}

	@Override
	public List<StudentDTO> getAll() {
		return repo.findAll().stream().map(this::mapToDto).toList();
	}

	@Override
	public StudentDTO getById(int id) {
		Student s =  repo.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found"));
		return mapToDto(s);
	}

	@Override
	public String delete(int id) {
		repo.deleteById(id);
		return "Deleted";
	}
	
	private StudentDTO mapToDto(Student s) {
		StudentDTO dto= new StudentDTO();
		dto.setId(s.getId());
		dto.setName(s.getName());
		dto.setEmail(s.getEmail());
		return dto;
	}
	
	private Student mapToEntity(StudentDTO dto) {
        Student s = new Student();
        s.setId(dto.getId());
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        return s;
    }
	
	
}
