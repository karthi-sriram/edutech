package com.example.edu_tech.model;
import javax.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StateAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stateAdminId;
    @ManyToOne
    @JoinColumn(name="stateId")
    private State state;
    @ManyToOne
    @JoinColumn(name="UserRoleId")
    private UserRoles userRoles;

}
