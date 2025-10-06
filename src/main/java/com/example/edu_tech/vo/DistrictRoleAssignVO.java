package com.example.edu_tech.vo;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DistrictRoleAssignVO {
    private UsersVO usersVO;
    private RolesVO rolesVO;
    private DistrictVO districtVO;
}
