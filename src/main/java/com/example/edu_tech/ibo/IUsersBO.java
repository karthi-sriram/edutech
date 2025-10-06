package com.example.edu_tech.ibo;

import com.example.edu_tech.model.UserRoles;
import com.example.edu_tech.model.Users;
import com.example.edu_tech.vo.APIResponseVO;
import com.example.edu_tech.vo.LoginVO;
import com.example.edu_tech.vo.UsersVO;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface IUsersBO {
   // APIResponseVO registerUser(UsersVO usersVO);
    APIResponseVO addUser(UsersVO usersVO);
    Users getUserData(String userName);
    LoginVO login(UsersVO usersVO);
    List<UsersVO> getListOfDefaultUser();
    ResponseEntity<APIResponseVO> CreateUserWithRole(UsersVO usersVO);

}
