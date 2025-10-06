package com.example.edu_tech.vo;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SchoolGradeVO {


    private Long SchoolGradeVO;
    private GradeVO gradeVO;
    private SchoolVO schoolVO;


}
