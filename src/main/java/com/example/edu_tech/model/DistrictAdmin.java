package com.example.edu_tech.model;
import lombok.*;

import javax.persistence.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DistrictAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long districtAdminId;


    @ManyToOne
    @JoinColumn(name="districtId")
    private District district;


    @ManyToOne
    @JoinColumn(name = "UserRoleId")
    private UserRoles userRoles;

}
