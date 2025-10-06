package com.example.edu_tech.model;
import lombok.*;

import javax.persistence.*;
import javax.persistence.Entity;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class District {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long districtId;
    private String districtName;
    @ManyToOne
    @JoinColumn(name = "stateId")
    private State state;
    @OneToMany(cascade =CascadeType.ALL,mappedBy = "district")
    private List <School> school;


}
