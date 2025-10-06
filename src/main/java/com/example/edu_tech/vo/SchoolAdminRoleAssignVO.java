package com.example.edu_tech.vo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class SchoolAdminRoleAssignVO {
    private UsersVO usersVO;
    private RolesVO rolesVO;
    private SchoolVO schoolVO;
}
