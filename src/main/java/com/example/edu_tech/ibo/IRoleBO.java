package com.example.edu_tech.ibo;

import com.example.edu_tech.vo.*;

import java.util.List;

public interface IRoleBO {


    List<UsersVO> getDefaultUser();

    List<RolesVO> getListOfRoles();

    APIResponseVO assignStateAdminRole(StateAdminRoleAssignVO stateAdminRoleAssignVO);

    public APIResponseVO assingDistrictAdminRole(DistrictRoleAssignVO districtRoleAssignVO);

    APIResponseVO assignSchoolAdminRole(SchoolAdminRoleAssignVO schoolAdminRoleAssignVO);
}
