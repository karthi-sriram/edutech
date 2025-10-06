package com.example.edu_tech.vo;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StateAdminRoleAssignVO {

    private UsersVO usersVO;
    private RolesVO rolesVO;
    private StateVO stateVO;

}
