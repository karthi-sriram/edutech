package com.example.edu_tech.vo;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserRolesVO {

    private Long UserRoleId;
    private UsersVO usersVO;
    private RolesVO rolesVO;

}
