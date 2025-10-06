package com.example.edu_tech.vo;
import lombok.*;
import java.util.List;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DistrictVO {

    private Long district_Id;
    private String district_Name;
    private StateVO stateVO;
    private List <SchoolVO> schoolVOS;


}
