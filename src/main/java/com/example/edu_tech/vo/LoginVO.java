package com.example.edu_tech.vo;

import lombok.*;

import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginVO {

    private Long userId;
    private Set<RolesVO> rolesVO;
    private String jwtToken;

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }



    public Set<RolesVO> getRolesVO() {
        return rolesVO;
    }

    public void setRolesVO(Set<RolesVO> rolesVO) {
        this.rolesVO = rolesVO;
    }




}
