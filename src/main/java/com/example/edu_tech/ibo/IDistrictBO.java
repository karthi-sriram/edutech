package com.example.edu_tech.ibo;

import com.example.edu_tech.vo.DistrictVO;

import java.util.List;

public interface IDistrictBO {

    public List<DistrictVO> getDistrictOfSpecificState(Long stateId);


}
