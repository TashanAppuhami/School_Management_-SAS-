package edu.icet.service;

import edu.icet.dto.SchoolDto;

import java.util.List;

public interface SchoolService {
    void addSchool(SchoolDto schoolDto);
    void updateSchool(SchoolDto schoolDto);
    void deleteSchool(Integer schoolDto);
    SchoolDto findSchoolById(Integer schoolId);
    List<SchoolDto> getAll();
    List<SchoolDto> getSchoolsByName(String schoolName);
}
