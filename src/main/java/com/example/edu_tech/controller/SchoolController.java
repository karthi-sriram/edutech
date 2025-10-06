package com.example.edu_tech.controller;

import com.example.edu_tech.service.SchoolService;
import com.example.edu_tech.vo.APIResponseVO;
import com.example.edu_tech.vo.DistrictVO;
import com.example.edu_tech.vo.SchoolVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SchoolController {

    private SchoolService schoolService;

    SchoolController(SchoolService schoolService){
        this.schoolService=schoolService;
    }

    @GetMapping("getSchoolOfSpecificDistrict/{districtId}")
    public List<SchoolVO> getSchoolOfSpecificDistrict(@PathVariable("districtId")Long districtId){
        return schoolService.getSchoolOfSpecificDistrict(districtId);
    }


}
