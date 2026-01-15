package edu.icet.dto;

import edu.icet.util.Gender;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class TeacherDto {
    private  Integer id;
    private Integer schoolId;
    private String name;
    private String subjectId;
    private String phone;
    private String address;
    private Gender gender;
}
