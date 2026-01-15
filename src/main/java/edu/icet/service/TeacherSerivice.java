package edu.icet.service;

import edu.icet.dto.TeacherDto;

import java.util.List;

public interface TeacherSerivice {
    void addTeacher(TeacherDto teacher);
    void upateTeacher(TeacherDto teacher);
    void deleteTeacher(Integer id);
    TeacherDto findTeacherDtoById(Integer id);
    List<TeacherDto> findTeacherDtoByName(String name);
    List<TeacherDto> getAll();

}
