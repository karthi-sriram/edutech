package com.example.edu_tech.bo;
import com.example.edu_tech.ibo.ISchoolBO;
import com.example.edu_tech.model.School;
import com.example.edu_tech.repo.SchoolRepo;
import com.example.edu_tech.vo.SchoolVO;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class SchoolBO implements ISchoolBO {

    SchoolRepo schoolRepo;

    public SchoolBO(SchoolRepo schoolRepo){
        this.schoolRepo=schoolRepo;
    }

    @Override
    public List<SchoolVO> getSchoolOfSpecificDistrict(Long districtId) {
        List<School>schools= schoolRepo.findAllSchoolByDistrictId(districtId);
        List<SchoolVO>schoolVOS=new ArrayList<>();
        for(School school:schools){
            SchoolVO schoolVO=new SchoolVO();
            schoolVO.setSchoolId(school.getSchoolId());
            schoolVO.setSchoolName(school.getSchoolName());
            schoolVOS.add(schoolVO);
        }
        return schoolVOS;
    }
}
