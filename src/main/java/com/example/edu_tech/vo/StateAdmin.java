package com.example.edu_tech.vo;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StateAdmin {

    private Long stateAdminId;
    private StateVO stateVO;
    private UserRolesVO userRolesVO;

}
