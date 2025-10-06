package com.example.edu_tech.vo;

import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SchoolVO {

    private Long schoolId;
    private String schoolName;
    private DistrictVO districtVO;
    private  AddressVO addressVO;


}
