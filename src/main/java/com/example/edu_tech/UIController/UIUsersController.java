package com.example.edu_tech.UIController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ui/view")
public class UIUsersController {

    @GetMapping("/login-landing-page")
    public String loginpage(){
        return "loginpage";
    }

    @GetMapping("/user-role-selection")
    public String userRoleSelection(){
        return "userroleselection";
    }

    @GetMapping("/superadmin-dashboard")
    public String superAdminDashboard(){
        return "superadmin-dashboard";
    }

    @GetMapping("/getAll-Default-Users")
    public String getAllDefaultUsers(){
        return "getAllDefaultUser";
    }

}
