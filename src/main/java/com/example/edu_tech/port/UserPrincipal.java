package com.example.edu_tech.port;
import com.example.edu_tech.model.Users;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.stream.Collectors;

@Getter
public class UserPrincipal implements UserDetails {

    private final Users users;

    public UserPrincipal(Users users){
        this.users=users;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return users.getUserRoles().stream().map(role->{
            return new SimpleGrantedAuthority("ROLE_"+ role.getRoles().getRoleName());
        }).collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return users.getPassword();
    }

    public String getEmailId(){
        return users.getEmail();
    }

    @Override
    public String getUsername() {
        return users.getUserName();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }


}
