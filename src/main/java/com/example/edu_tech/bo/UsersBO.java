package com.example.edu_tech.bo;
import com.example.edu_tech.exception.RoleNotFoundException;
import com.example.edu_tech.exception.UserNotFoundException;
import com.example.edu_tech.helpermethods.HelperMethods;
import com.example.edu_tech.ibo.IUsersBO;
import com.example.edu_tech.model.*;
import com.example.edu_tech.port.UserPrincipal;
import com.example.edu_tech.repo.RolesRepo;
import com.example.edu_tech.repo.UserRoleRepo;
import com.example.edu_tech.repo.UsersRepo;
import com.example.edu_tech.vo.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


@Component
public class UsersBO implements IUsersBO {

    private RolesRepo rolesRepo;
    private UsersRepo usersRepo;
    private HelperMethods helperMethods;
    private UserRoleRepo userRoleRepo;
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private AuthenticationManager authenticationManager;
    private JWTBO jwtbo;

    public UsersBO(RolesRepo rolesRepo,UsersRepo usersRepo,HelperMethods helperMethods,UserRoleRepo userRoleRepo,BCryptPasswordEncoder bCryptPasswordEncoder,AuthenticationManager authenticationManager,JWTBO jwtbo){
        this.userRoleRepo=userRoleRepo;
        this.usersRepo=usersRepo;
        this.helperMethods=helperMethods;
        this.rolesRepo=rolesRepo;
        this.bCryptPasswordEncoder=bCryptPasswordEncoder;
        this.authenticationManager=authenticationManager;
        this.jwtbo=jwtbo;
    }

    //RegisterMethod
    @Override
    @Transactional
    public APIResponseVO addUser(UsersVO usersVO) {


        String encodedCodedPassword=bCryptPasswordEncoder.encode(usersVO.getPassword());
        Users users = new Users();
        users.setUserName(usersVO.getUserName());
        users.setGender(Gender.valueOf(usersVO.getGender().toUpperCase()));
        users.setEmail(usersVO.getEmail());
        users.setPassword(encodedCodedPassword);
        Roles roles=rolesRepo.findByRoleName("APPUSER");
        if(roles==null){
            throw new RoleNotFoundException("role not Found Exception");
        }

        Set<UserRoles>userRolesSet=new HashSet<>();
        UserRoles userRoles=new UserRoles();
        userRoles.setUsers(users);
        userRoles.setRoles(roles);
        userRolesSet.add(userRoles);
        users.setUserRoles(userRolesSet);
        usersRepo.save(users);


        APIResponseVO apiResponseVO=new APIResponseVO();
        apiResponseVO.setStatusCode(200);
        apiResponseVO.setResponse("user data can be saved successfully");
        apiResponseVO.setLocalDateTime(LocalDateTime.now());
        return apiResponseVO;
        //helperMethods.postapiResponseVOResponseEntity(users);
    }

    @Override
    public Users getUserData(String username) {
            Users users = usersRepo.findByUserName(username);
           if(users==null){
               throw new UserNotFoundException("Users Not Found Exception");
           }
            return users;
    }

    @Override
    public LoginVO login(UsersVO usersVO) {
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(usersVO.getEmail(), usersVO.getPassword()));
        UserPrincipal userPrincipal = (UserPrincipal) authenticate.getPrincipal();

        if(userPrincipal.getUsers()==null){
            throw new UserNotFoundException("userNotFoundException");
        }

       Users user=usersRepo.findByEmail(usersVO.getEmail());
       Set<UserRoles>userRolesSet=userPrincipal.getUsers().getUserRoles();
       Set<Roles>rolesSet= userRolesSet.stream()
               .map(UserRoles::getRoles)
               .collect(Collectors.toSet());

       Set<RolesVO>rolesVOSet=rolesSet.stream()
               .map(roles -> {
                   RolesVO rolesVO=new RolesVO();
                   rolesVO.setRoleName(roles.getRoleName());
                   rolesVO.setRoleId(roles.getRoleId());
                   return rolesVO;
               })
               .collect(Collectors.toSet());
        String jwtToken=jwtbo.generateJWTToken(userPrincipal);
        LoginVO loginVO=new LoginVO();
        loginVO.setJwtToken(jwtToken);
        loginVO.setUserId(userPrincipal.getUsers().getUserId());
        loginVO.setRolesVO(rolesVOSet);
        return loginVO;
    }

    @Override
    public List<UsersVO> getListOfDefaultUser() {
        return Collections.emptyList();
    }

    @Override
    public ResponseEntity<APIResponseVO> CreateUserWithRole(UsersVO usersVO) {



        return null;
    }

//    @Override
//    public List<UsersVO> getListOfDefaultUser() {
//
//        return ;
//    }


}




