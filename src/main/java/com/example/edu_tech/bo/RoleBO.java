package com.example.edu_tech.bo;
import com.example.edu_tech.ibo.IRoleBO;
import com.example.edu_tech.model.*;
import com.example.edu_tech.model.StateAdmin;
import com.example.edu_tech.repo.*;
import com.example.edu_tech.vo.*;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class RoleBO implements IRoleBO {


    private UserRoleRepo userRoleRepo;
    private RolesRepo rolesRepo;
    private StateAdminRepo stateAdminRepo;
    private DistrictAdminRepo districtAdminRepo;
    private SchoolAdminRepo schoolAdminRepo;
    private DistrictRepo districtRepo;

    public RoleBO(DistrictRepo districtRepo,UserRoleRepo userRoleRepo,RolesRepo rolesRepo,StateAdminRepo stateAdminRepo,DistrictAdminRepo districtAdminRepo,SchoolAdminRepo schoolAdminRepo){
        this.userRoleRepo=userRoleRepo;
        this.rolesRepo=rolesRepo;
        this.stateAdminRepo=stateAdminRepo;
        this.districtAdminRepo=districtAdminRepo;
        this.schoolAdminRepo=schoolAdminRepo;
        this.districtRepo=districtRepo;

    }

    //get default users
    @Override
    public List<UsersVO> getDefaultUser() {

        List<UsersVO>usersVOList=new ArrayList<>();
        List<Users>usersList=userRoleRepo.findUsersByRoleId(1L);


       List<Users>usersList1= usersList.stream().filter(users -> {
            boolean b = users.getUserRoles()!=null &&users.getUserRoles().size() <=1;
            return b;
        }).collect(Collectors.toList());

        for(Users users:usersList1){
            UsersVO usersVO=new UsersVO();
            usersVO.setUserId(users.getUserId());
            usersVO.setUserName(users.getUserName());
            usersVO.setEmail(users.getEmail());
            usersVOList.add(usersVO);
        }
        return usersVOList;
    }


    //get list of roles
    @Override
    public List<RolesVO> getListOfRoles() {

        List<Roles>roles=rolesRepo.findAll();
        List<RolesVO>rolesVOS=new ArrayList<>();
        
        

        for(Roles roles1:roles){
            RolesVO rolesVO=new RolesVO();
            rolesVO.setRoleName(roles1.getRoleName());
            rolesVO.setRoleId(roles1.getRoleId());
            rolesVOS.add(rolesVO);
        }
        return rolesVOS;
    }


    //assign role for stateAdmin

    @Override
    public APIResponseVO assignStateAdminRole(StateAdminRoleAssignVO stateAdminRoleAssignVO) {


        State state=new State();
        state.setStateId(stateAdminRoleAssignVO.getStateVO().getStateId());
        Long userId=stateAdminRoleAssignVO.getUsersVO().getUserId();
        Long roleId=stateAdminRoleAssignVO.getRolesVO().getRoleId();

        Optional<UserRoles> userRoles1 = userRoleRepo.findUserRolesByUserIdAndRoleId(userId,roleId);

        if (userRoles1.isPresent()){
            StateAdmin stateAdmin=new StateAdmin();
            stateAdmin.setUserRoles(userRoles1.get());
            stateAdmin.setState(state);
        }

        else {

            Roles roles=new Roles();
            roles.setRoleId(stateAdminRoleAssignVO.getRolesVO().getRoleId());

            Users users=new Users();
            users.setUserId(stateAdminRoleAssignVO.getUsersVO().getUserId());

            UserRoles userRoles =new UserRoles();
            userRoles.setUsers(users);
            userRoles.setRoles(roles);

            userRoleRepo.save(userRoles);

            StateAdmin stateAdmin=new StateAdmin();
            stateAdmin.setUserRoles(userRoles);
            stateAdmin.setState(state);

            stateAdminRepo.save(stateAdmin);

        }


        APIResponseVO apiResponseVO=new APIResponseVO();
        apiResponseVO.setStatusCode(201);
        apiResponseVO.setResponse("StateAdminRoleCanBeSuccessfullyAssigned");
        apiResponseVO.setLocalDateTime(LocalDateTime.now());


        return apiResponseVO;
    }

    @Override
    @Transactional
    public APIResponseVO assingDistrictAdminRole(DistrictRoleAssignVO districtRoleAssignVO) {
        // Create and set District
        District district = new District();
        district.setDistrictId(districtRoleAssignVO.getDistrictVO().getDistrict_Id());
        districtRepo.save(district);


        // Extract userId and roleId
        Long userId = districtRoleAssignVO.getUsersVO().getUserId();
        Long roleId = districtRoleAssignVO.getRolesVO().getRoleId();

        // Check if UserRoles already exists
        Optional<UserRoles> userRolesOptional = userRoleRepo.findUserRolesByUserIdAndRoleId(userId, roleId);

        UserRoles userRoles;

        if (userRolesOptional.isPresent()) {
            userRoles = userRolesOptional.get();
        } else {
            // Create new UserRoles
            Roles roles = new Roles();
            roles.setRoleId(roleId);

            Users users = new Users();
            users.setUserId(userId);

            userRoles = new UserRoles();
            userRoles.setUsers(users);
            userRoles.setRoles(roles);

            userRoleRepo.save(userRoles);
        }

        // Create and save DistrictAdmin
        DistrictAdmin districtAdmin = new DistrictAdmin();
        districtAdmin.setUserRoles(userRoles);
        districtAdmin.setDistrict(district);

        districtAdminRepo.save(districtAdmin);

        // Prepare response
        APIResponseVO apiResponseVO = new APIResponseVO();
        apiResponseVO.setStatusCode(201);
        apiResponseVO.setResponse("DistrictAdminRoleCanBeSuccessfullyAssigned");
        apiResponseVO.setLocalDateTime(LocalDateTime.now());

        return apiResponseVO;
    }

    @Override
    public APIResponseVO assignSchoolAdminRole(SchoolAdminRoleAssignVO schoolAdminRoleAssignVO) {


            // Create and set School
            School school = new School();
            school.setSchoolId(schoolAdminRoleAssignVO.getSchoolVO().getSchoolId());

            // Extract userId and roleId
            Long userId = schoolAdminRoleAssignVO.getUsersVO().getUserId();
            Long roleId =schoolAdminRoleAssignVO.getRolesVO().getRoleId();

            // Check if UserRoles already exists
            Optional<UserRoles> userRolesOptional = userRoleRepo.findUserRolesByUserIdAndRoleId(userId, roleId);

            UserRoles userRoles;

            if (userRolesOptional.isPresent()) {
                userRoles = userRolesOptional.get();
            } else {
                // Create new UserRoles
                Roles roles = new Roles();
                roles.setRoleId(roleId);

                Users users = new Users();
                users.setUserId(userId);

                userRoles = new UserRoles();
                userRoles.setUsers(users);
                userRoles.setRoles(roles);

               UserRoles userRoles1= userRoleRepo.save(userRoles);
            }

            // Create and save SchoolAdmin
            SchoolAdmin schoolAdmin = new SchoolAdmin();
            schoolAdmin.setUserRoles(userRoles);
            schoolAdmin.setSchool(school);

            schoolAdminRepo.save(schoolAdmin);

            // Prepare response
            APIResponseVO apiResponseVO = new APIResponseVO();
            apiResponseVO.setStatusCode(201);
            apiResponseVO.setResponse("SchoolAdminRoleCanBeSuccessfullyAssigned");
            apiResponseVO.setLocalDateTime(LocalDateTime.now());

            return apiResponseVO;
        }




}