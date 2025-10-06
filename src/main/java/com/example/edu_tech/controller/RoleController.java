package com.example.edu_tech.controller;
import com.example.edu_tech.service.RoleService;
import com.example.edu_tech.vo.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class RoleController {

    RoleService roleService;
    public RoleController(RoleService roleService){
        this.roleService=roleService;
    }


    @GetMapping("/getDefaultUser")
    public List<UsersVO> getDefaultUser(){
        return roleService.getDefaultUser();
    }


    @GetMapping("/getListOfRoles")
    public List<RolesVO>getListOfRoles(){
        return roleService.getListOfRoles();
    }


    @PostMapping("/assignStateAdminRole")
    public ResponseEntity<APIResponseVO> assignStateAdminRole(@RequestBody StateAdminRoleAssignVO stateAdminRoleAssignVO){
         APIResponseVO apiResponseVO=roleService.assignStateAdminRole(stateAdminRoleAssignVO);
         return ResponseEntity.ok(apiResponseVO);

    }

    @PostMapping("/assignDistrictAdminRole")
    public ResponseEntity<APIResponseVO>assingDistrictAdminRole(@RequestBody DistrictRoleAssignVO districtRoleAssignVO){
        APIResponseVO apiResponseVO = roleService.assingDistrictAdminRole(districtRoleAssignVO);
        return ResponseEntity.ok(apiResponseVO);
    }

    @PostMapping("/assignSchoolAdminRole")
    public ResponseEntity<APIResponseVO>assignSchoolAdminRole(@RequestBody SchoolAdminRoleAssignVO schoolAdminRoleAssignVO){
        APIResponseVO apiResponseVO=roleService.assignSchoolAdminRole(schoolAdminRoleAssignVO);
        return ResponseEntity.ok(apiResponseVO);
    }



}
