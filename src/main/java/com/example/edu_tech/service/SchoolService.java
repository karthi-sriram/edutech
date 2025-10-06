package com.example.edu_tech.service;

import com.example.edu_tech.ibo.ISchoolBO;
import com.example.edu_tech.vo.DistrictVO;
import com.example.edu_tech.vo.SchoolVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolService {

    private ISchoolBO iSchoolBO;
    SchoolService(ISchoolBO iSchoolBO){
        this.iSchoolBO=iSchoolBO;
    }

    public List<SchoolVO> getSchoolOfSpecificDistrict(Long districtId) {
        return iSchoolBO.getSchoolOfSpecificDistrict(districtId);
    }


}
