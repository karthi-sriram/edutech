package com.example.edu_tech.vo;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentsVO {

    private Long studentId;
    private String studentName;
    private GradeVO gradeVO;

}
