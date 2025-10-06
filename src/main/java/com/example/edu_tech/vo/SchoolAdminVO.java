package com.example.edu_tech.vo;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SchoolAdminVO {

    private Long school_Admin;
    private SchoolVO schoolVO;
    private UserRolesVO userRolesVO;

}
