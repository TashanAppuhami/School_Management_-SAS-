package edu.icet.service.impl;

import edu.icet.dto.TeacherDto;
import edu.icet.entity.TeacherEntity;
import edu.icet.repository.TeacherRepository;
import edu.icet.service.TeacherSerivice;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherSerivice {

    final TeacherRepository teacherRepository;

    @Override
    public void addTeacher(TeacherDto teacher) {
        TeacherEntity teacherEntity = new TeacherEntity();

        teacherEntity.setSchoolId(teacher.getSchoolId());
        teacherEntity.setName(teacher.getName());
        teacherEntity.setPhone(teacher.getPhone());
        teacherEntity.setSubject(teacher.getSubject());
        teacherEntity.setAddress(teacher.getAddress());
        teacherEntity.setGender(teacher.getGender());

        teacherRepository.save(teacherEntity);
    }

    @Override
    public void upateTeacher(TeacherDto teacher) {
        TeacherEntity teacherEntity = new TeacherEntity();

        teacherEntity.setId(teacher.getId());
        teacherEntity.setSchoolId(teacher.getSchoolId());
        teacherEntity.setName(teacher.getName());
        teacherEntity.setPhone(teacher.getPhone());
        teacherEntity.setSubject(teacher.getSubject());
        teacherEntity.setAddress(teacher.getAddress());
        teacherEntity.setGender(teacher.getGender());

        teacherRepository.save(teacherEntity);

    }

    @Override
    public void deleteTeacher(Integer id) {
        teacherRepository.deleteById(id);
    }

    @Override
    public TeacherDto findTeacherDtoById(Integer id) {
        TeacherDto teacherDto = new TeacherDto();
        TeacherEntity teacherEntity = teacherRepository.findById(id).get();

        teacherDto.setId(teacherEntity.getId());
        teacherDto.setSchoolId(teacherEntity.getSchoolId());
        teacherDto.setName(teacherEntity.getName());
        teacherDto.setPhone(teacherEntity.getPhone());
        teacherDto.setSubject(teacherEntity.getSubject());
        teacherDto.setAddress(teacherEntity.getAddress());
        teacherDto.setGender(teacherEntity.getGender());

        return teacherDto;
    }

    @Override
    public List<TeacherDto> findTeacherDtoByName(String name) {
        return List.of();
    }

    @Override
    public List<TeacherDto> getAll() {
        List<TeacherEntity> all = teacherRepository.findAll();
        ArrayList<TeacherDto> teacherDtos = new ArrayList<>();

        all.forEach(teacherEntity -> {
            TeacherDto teacherDto = new TeacherDto();
            teacherDto.setId(teacherEntity.getId());
            teacherDto.setSchoolId(teacherEntity.getSchoolId());
            teacherDto.setName(teacherEntity.getName());
            teacherDto.setPhone(teacherEntity.getPhone());
            teacherDto.setSubject(teacherEntity.getSubject());
            teacherDto.setAddress(teacherEntity.getAddress());
            teacherDto.setGender(teacherEntity.getGender());

            teacherDtos.add(teacherDto);
        });
        return teacherDtos;

    }
}
