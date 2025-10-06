package com.example.edu_tech.service;

import com.example.edu_tech.ibo.IDistrictBO;
import com.example.edu_tech.vo.DistrictVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistrictService {

    IDistrictBO iDistrictBO;

    public DistrictService(IDistrictBO iDistrictBO){
        this.iDistrictBO=iDistrictBO;
    }

    public List<DistrictVO> getDistrictOfSpecificState(Long stateId){
        return iDistrictBO.getDistrictOfSpecificState(stateId) ;
    }
}
