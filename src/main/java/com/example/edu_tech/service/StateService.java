package com.example.edu_tech.service;

import com.example.edu_tech.ibo.IStateBO;
import com.example.edu_tech.vo.StateVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StateService {

    IStateBO iStateBO;

    public StateService(IStateBO iStateBO){
        this.iStateBO=iStateBO;
    }

    public List<StateVO> getAllState() {
        return iStateBO.getAllState();
    }
}
