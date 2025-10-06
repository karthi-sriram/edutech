package com.example.edu_tech.bo;

import com.example.edu_tech.ibo.IDistrictBO;
import com.example.edu_tech.model.District;
import com.example.edu_tech.repo.DistrictRepo;
import com.example.edu_tech.vo.DistrictVO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DistrictBO implements IDistrictBO {

    DistrictRepo districtRepo;

    public DistrictBO(DistrictRepo districtRepo){
        this.districtRepo=districtRepo;
    }

    public List<DistrictVO> getDistrictOfSpecificState(Long stateId){
        List<DistrictVO>districtVOList=new ArrayList<>();
        List<District>districtList=districtRepo.findAllDistrictByStateId(stateId);
        for(District district:districtList){
            DistrictVO districtVO=new DistrictVO();
            districtVO.setDistrict_Id(district.getDistrictId());
            districtVO.setDistrict_Name(district.getDistrictName());
            districtVOList.add(districtVO);
        }
        return districtVOList;
    }








}
