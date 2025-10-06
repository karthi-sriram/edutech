package com.example.edu_tech.model;
import javax.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class SchoolAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long school_Admin;

    @ManyToOne
    @JoinColumn(name = "schoolId")
    private School school;

    @OneToOne
    @JoinColumn(name="UserRoleId")
    private UserRoles userRoles;

}
