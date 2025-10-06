package com.example.edu_tech.vo;

import com.example.edu_tech.model.SchoolGrade;
import com.example.edu_tech.model.Students;
import lombok.*;

import javax.persistence.*;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClassRoomVO {

    private Long classroomId;
    private String classroomName;
    private SchoolGrade schoolGrade;
    private Set<Students> studentsSet;

}
