package com.example.edu_tech.model;
import lombok.*;
import javax.persistence.*;
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Grade {

    @Id
    @GeneratedValue
    private Long gradeId;
    private String gradeName;
    @ManyToOne
    @JoinColumn(name = "schoolId",nullable = false)
    private School school;


}
