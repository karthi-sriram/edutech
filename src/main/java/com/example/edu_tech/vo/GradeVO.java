package com.example.edu_tech.vo;

import lombok.*;


@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GradeVO {


    private Long grade_Id;
    private String grade_Name;
    private Integer grade;
    private SchoolVO schoolVO;



}
