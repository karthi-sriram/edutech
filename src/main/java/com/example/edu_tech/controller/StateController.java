package com.example.edu_tech.controller;

import com.example.edu_tech.service.StateService;
import com.example.edu_tech.vo.StateVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StateController {

    private StateService stateService;

    public StateController(StateService stateService){
        this.stateService=stateService;
    }

    @GetMapping("getAllState")
    public List<StateVO> getAllState(){
        return stateService.getAllState();
    }

}
