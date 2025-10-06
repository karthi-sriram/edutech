package com.example.edu_tech.model;

import lombok.*;

import javax.persistence.*;
import javax.persistence.criteria.CriteriaBuilder;

@Entity
@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SchoolGrade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long schoolGradeId;

    @ManyToOne
    @JoinColumn(name = "schoolId")
    private School school;

    @ManyToOne
    @JoinColumn(name="gradeId")
    private Grade grade;


}
