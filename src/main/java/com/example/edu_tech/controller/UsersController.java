package com.example.edu_tech.controller;
import com.example.edu_tech.helpermethods.HelperMethods;
import com.example.edu_tech.model.UserRoles;
import com.example.edu_tech.model.Users;
import com.example.edu_tech.service.UsersService;
import com.example.edu_tech.vo.APIResponseVO;
import com.example.edu_tech.vo.LoginVO;
import com.example.edu_tech.vo.UsersVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
public class UsersController {

    private UsersService usersService;
    private HelperMethods helperMethods;
    public UsersController(UsersService usersService,HelperMethods helperMethods){
        this.usersService=usersService;
        this.helperMethods=helperMethods;
    }


    @PostMapping("/createUser")
    public ResponseEntity<APIResponseVO> addUser(@RequestBody UsersVO usersVO){
       APIResponseVO responseVO = usersService.registerUser(usersVO);
       return ResponseEntity.status(201).body(responseVO);
    }

    @GetMapping("/getListOfDefaultUser")
    public List<UsersVO> getListOfDefaultUser(){
        return usersService.getListOfDefaultUser();
    }


    @GetMapping("/getUserData/{userName}")
    public Users getUserData(@PathVariable  String userName){
        return usersService.getUserData(userName);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginVO> login(@RequestBody UsersVO usersVO){
       return ResponseEntity.ok(usersService.login(usersVO));
    }

    @PostMapping("/CreateUserWithRole")
    public ResponseEntity<APIResponseVO>CreateUserWithRole(@RequestBody UsersVO usersVO){
        return usersService.CreateUserWithRole(usersVO);
    }





}
