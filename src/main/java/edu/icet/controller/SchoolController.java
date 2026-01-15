package edu.icet.controller;

import edu.icet.dto.SchoolDto;
import edu.icet.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/school")
@RequiredArgsConstructor
public class SchoolController {

    final SchoolService schoolService;

    @PostMapping("/add")
    public void addSchool(@RequestBody SchoolDto schoolDto) {
        schoolService.addSchool(schoolDto);
    }

    @PutMapping("/update")
    public void updateSchool(@RequestBody SchoolDto schoolDto) {
        schoolService.updateSchool(schoolDto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteSchool(@RequestBody Integer id) {
        schoolService.deleteSchool(id);
    }

    @GetMapping("/find-by-id/{id}")
    public SchoolDto findSchoolById(@PathVariable Integer id) {
        return schoolService.findSchoolById(id);
    }

    @GetMapping("getAll")
    public List<SchoolDto> getAllSchools() {
        return schoolService.getAll();
    }

    @GetMapping("/getAll-by-name/{name}")
    public List<SchoolDto> getAllSchoolsByName(@PathVariable String name) {
        return schoolService.getSchoolsByName(name);
    }
}
