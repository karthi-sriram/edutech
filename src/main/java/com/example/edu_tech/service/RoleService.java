package com.example.edu_tech.service;

import com.example.edu_tech.ibo.IRoleBO;
import com.example.edu_tech.vo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoleService {

    IRoleBO iRoleBO;

    public RoleService(IRoleBO iRoleBO){
        this.iRoleBO=iRoleBO;
    }


    public List<UsersVO> getDefaultUser(){
       return iRoleBO.getDefaultUser();
    }

    public List<RolesVO> getListOfRoles() {
        return iRoleBO.getListOfRoles();
    }

    public  APIResponseVO assignStateAdminRole(StateAdminRoleAssignVO stateAdminRoleAssignVO) {

        return iRoleBO.assignStateAdminRole(stateAdminRoleAssignVO);
    }

    @Transactional
    public APIResponseVO assingDistrictAdminRole(DistrictRoleAssignVO districtRoleAssignVO){
        return iRoleBO.assingDistrictAdminRole(districtRoleAssignVO);
    }

    public APIResponseVO assignSchoolAdminRole(SchoolAdminRoleAssignVO schoolAdminRoleAssignVO) {
        return iRoleBO.assignSchoolAdminRole(schoolAdminRoleAssignVO);
    }
}
