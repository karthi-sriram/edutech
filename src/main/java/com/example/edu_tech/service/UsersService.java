package com.example.edu_tech.service;

import com.example.edu_tech.ibo.IUsersBO;
import com.example.edu_tech.model.UserRoles;
import com.example.edu_tech.model.Users;
import com.example.edu_tech.vo.APIResponseVO;
import com.example.edu_tech.vo.LoginVO;
import com.example.edu_tech.vo.UsersVO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class UsersService {

    private IUsersBO iUsersBO;
    UsersService(IUsersBO iUsersBO){
        this.iUsersBO=iUsersBO;
    }
    public APIResponseVO registerUser(UsersVO usersVO) {
        return  iUsersBO.addUser(usersVO);
    }
    public Users getUserData(String userName) {
        return iUsersBO.getUserData(userName);
    }
    public LoginVO login(UsersVO usersVO) {
        return iUsersBO.login(usersVO);
    }


    public List<UsersVO> getListOfDefaultUser() {
        return iUsersBO.getListOfDefaultUser();
    }

    public ResponseEntity<APIResponseVO> CreateUserWithRole(UsersVO usersVO) {
        return iUsersBO.CreateUserWithRole(usersVO);
    }
}
