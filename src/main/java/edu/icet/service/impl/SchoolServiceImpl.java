package edu.icet.service.impl;

import edu.icet.dto.SchoolDto;
import edu.icet.entity.SchoolEntity;
import edu.icet.repository.SchoolRepository;
import edu.icet.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {

    final SchoolRepository schoolRepository;
    final ModelMapper mapper;

    @Override
    public void addSchool(SchoolDto schoolDto) {
        schoolRepository.save(mapper.map(schoolDto, SchoolEntity.class));
    }

    @Override
    public void updateSchool(SchoolDto schoolDto) {
        schoolRepository.save(mapper.map(schoolDto, SchoolEntity.class));
    }

    @Override
    public void deleteSchool(Integer schoolId) {
        schoolRepository.deleteById(schoolId);
    }

    @Override
    public SchoolDto findSchoolById(Integer schoolId) {
        return mapper.map((findSchoolById(schoolId)),SchoolDto.class);
    }

    @Override
    public List<SchoolDto> getAll() {
        return (List<SchoolDto>) mapper.map((schoolRepository.findAll()),SchoolDto.class);
    }

    @Override
    public List<SchoolDto> getSchoolsByName(String schoolName) {
        return List.of();
    }
}
