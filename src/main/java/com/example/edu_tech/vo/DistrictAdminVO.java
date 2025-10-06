package com.example.edu_tech.vo;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DistrictAdminVO {

    private Long stateAdminId;
    private DistrictVO districtVO;
    private UserRolesVO userRolesVO;

}
