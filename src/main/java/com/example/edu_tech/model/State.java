package com.example.edu_tech.model;
import javax.persistence.*;

import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter

public class State {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stateId;
    private String stateName;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "state")
    List<District>districts;
}
