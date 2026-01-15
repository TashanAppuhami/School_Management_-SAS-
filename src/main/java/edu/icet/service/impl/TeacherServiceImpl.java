package edu.icet.service.impl;

import edu.icet.dto.StudentDto;
import edu.icet.dto.TeacherDto;
import edu.icet.entity.TeacherEntity;
import edu.icet.repository.TeacherRepository;
import edu.icet.service.TeacherSerivice;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherSerivice {

    final TeacherRepository teacherRepository;
    final ModelMapper mapper;

    @Override
    public void addTeacher(TeacherDto teacher) {
        TeacherEntity teacherEntity = mapper.map(teacher,TeacherEntity.class);
        teacherRepository.save(teacherEntity);
    }

    @Override
    public void upateTeacher(TeacherDto teacher) {
        TeacherEntity teacherEntity = mapper.map(teacher,TeacherEntity.class);
        teacherRepository.save(teacherEntity);

    }

    @Override
    public void deleteTeacher(Integer id) {
        teacherRepository.deleteById(id);
    }

    @Override
    public TeacherDto findTeacherDtoById(Integer id) {
        TeacherDto teacherDto =mapper.map((teacherRepository.findById(id).get()),TeacherDto.class);
        return teacherDto;
    }

    @Override
    public List<TeacherDto> findTeacherDtoByName(String name) {
        return List.of();
    }

    @Override
    public List<TeacherDto> getAll() {

        return (List<TeacherDto>) mapper.map((teacherRepository.findAll()), TeacherDto.class);
    }
}
