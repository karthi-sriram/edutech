package com.example.edu_tech.controller;
import com.example.edu_tech.service.DistrictService;
import com.example.edu_tech.vo.DistrictVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DistrictController {


    private DistrictService districtService;
    public DistrictController(DistrictService districtService){
        this.districtService=districtService;
    }

    @GetMapping("getDistrictOfSpecificState/{stateId}")
    public List<DistrictVO>getDistrictOfSpecificState(@PathVariable("stateId")Long stateId){
        return districtService.getDistrictOfSpecificState(stateId) ;
    }










}
