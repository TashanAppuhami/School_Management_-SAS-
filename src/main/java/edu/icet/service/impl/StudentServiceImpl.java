package edu.icet.service.impl;

import edu.icet.dto.StudentDto;
import edu.icet.entity.StudentEntity;
import edu.icet.repository.StudentRepository;
import edu.icet.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    final StudentRepository repository;

    final ModelMapper mapper;



    @Override
    public void addStudent(StudentDto studentDto) {
        StudentEntity studentEntity = mapper.map(studentDto, StudentEntity.class);

        repository.save(studentEntity);

    }

    @Override
    public void updateStudent(StudentDto studentDto) {
        StudentEntity studentEntity = mapper.map(studentDto, StudentEntity.class);

        repository.save(studentEntity);
    }

    @Override
    public void deleteStudent(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public StudentDto searchStudentById(Integer id) {

        return mapper.map((repository.findById(id).get()),StudentDto.class);
    }

    @Override
    public List<StudentDto> getAll() {

        return (List<StudentDto>) mapper.map(repository.findAll(), StudentDto.class);
    }

    @Override
    public List<StudentDto> searchByName(String name) {
        return List.of();
    }
}
