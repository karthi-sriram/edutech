package com.example.edu_tech.model;

import lombok.*;

import javax.persistence.*;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ClassRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long classroomId;
    private String classroomName;

    @OneToOne
    @JoinColumn(name = "schoolGradeId")
    private SchoolGrade schoolGrade;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "classRoom")
    private Set<Students> studentsSet;


}
