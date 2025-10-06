package com.example.edu_tech.vo;
import lombok.*;

import java.util.List;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StateVO {

    private Long stateId;
    private String stateName;
    List<DistrictVO>districtVOS;
}
