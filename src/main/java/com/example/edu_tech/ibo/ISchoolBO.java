package com.example.edu_tech.ibo;

import com.example.edu_tech.vo.DistrictVO;
import com.example.edu_tech.vo.SchoolVO;

import java.util.List;

public interface ISchoolBO {
    List<SchoolVO> getSchoolOfSpecificDistrict(Long districtId);
}
