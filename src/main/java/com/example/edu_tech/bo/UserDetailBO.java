package com.example.edu_tech.bo;
import com.example.edu_tech.model.Users;
import com.example.edu_tech.port.UserPrincipal;
import com.example.edu_tech.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class UserDetailBO implements UserDetailsService {

    @Autowired
    private  UsersRepo usersRepo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       Users users= usersRepo.findByEmail(email);
       if(users==null){
           throw new UsernameNotFoundException("User Not Found Exception");
       }
        return new UserPrincipal(users);
    }



}
