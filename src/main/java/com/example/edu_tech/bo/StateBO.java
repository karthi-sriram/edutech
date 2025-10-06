package com.example.edu_tech.bo;
import com.example.edu_tech.ibo.IStateBO;
import com.example.edu_tech.model.State;
import com.example.edu_tech.repo.StateRepo;
import com.example.edu_tech.vo.DistrictVO;
import com.example.edu_tech.vo.StateVO;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class StateBO implements IStateBO {

   StateRepo stateRepo;

    public StateBO(StateRepo stateRepo){
        this.stateRepo=stateRepo;
    }

    @Override
    public List<StateVO> getAllState() {

        List<State> states=  stateRepo.findAll(Sort.by("stateName").ascending());
        List<StateVO>stateVOS=new ArrayList<>();
        List<DistrictVO> districtVOS=new ArrayList<>();


        for(State state:states){
            StateVO stateVO=new StateVO();
            stateVO.setStateId(state.getStateId());
            stateVO.setStateName(state.getStateName());
            stateVOS.add(stateVO);
        }

        return stateVOS;
    }
}
