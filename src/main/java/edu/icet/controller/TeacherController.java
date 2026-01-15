package edu.icet.controller;

import edu.icet.dto.TeacherDto;
import edu.icet.service.TeacherSerivice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
@RequiredArgsConstructor
public class TeacherController {

    final TeacherSerivice teacherSerivice;

    @PostMapping("/add")
    public void addTeacher(@RequestBody TeacherDto teacherDto){
        teacherSerivice.addTeacher(teacherDto);
    }

    @PutMapping("/update")
    public void updateTeacher(@RequestBody TeacherDto teacherDto){
        teacherSerivice.upateTeacher(teacherDto);
    }

    @DeleteMapping("?delete/{id}")
    public void deleteTeacher(@PathVariable Integer id){
        teacherSerivice.deleteTeacher(id);
    }

    @GetMapping("/get-All")
    public List<TeacherDto> getAll(){
        return teacherSerivice.getAll();
    }

    @GetMapping("/get-by-id")
    public TeacherDto getTeacherDtoById(Integer id){
        return teacherSerivice.findTeacherDtoById(id);
    }

    @GetMapping("/getAll-by-name")
    public List<TeacherDto> getAllByName(String name){
        return  teacherSerivice.findTeacherDtoByName(name);
    }

}
