package com.example.edu_tech.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import javax.persistence.*;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class UserRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long UserRoleId;

    @ManyToOne
    @JoinColumn(name = "role_Id")
    private Roles roles;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = " userId")
    private Users users;

    @OneToMany(mappedBy = "userRoles",cascade = CascadeType.ALL)
    private List<StateAdmin> stateAdmin;

    @OneToMany(mappedBy = "userRoles",cascade = CascadeType.ALL)
    private List<DistrictAdmin> districtAdmin;


    @OneToMany(mappedBy = "userRoles",cascade = CascadeType.ALL)
    private List<SchoolAdmin> schoolAdmin;

    public Long getUserRoleId() {
        return UserRoleId;
    }

    public void setUserRoleId(Long userRoleId) {
        UserRoleId = userRoleId;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Roles getRoles() {
        return roles;
    }

    public void setRoles(Roles roles) {
        this.roles = roles;
    }

    public List<DistrictAdmin> getDistrictAdmin() {
        return districtAdmin;
    }

    public void setDistrictAdmin(List<DistrictAdmin> districtAdmin) {
        this.districtAdmin = districtAdmin;
    }

    public List<StateAdmin> getStateAdmin() {
        return stateAdmin;
    }

    public void setStateAdmin(List<StateAdmin> stateAdmin) {
        this.stateAdmin = stateAdmin;
    }

    public List<SchoolAdmin> getSchoolAdmin() {
        return schoolAdmin;
    }

    public void setSchoolAdmin(List<SchoolAdmin> schoolAdmin) {
        this.schoolAdmin = schoolAdmin;
    }







//    @Override
//    public boolean equals(Object o) {
//
//        if (o == null)
//            return false;
//
//        UserRoles userRoles = (UserRoles) o;
//        Objects.equals(userRoles.UserRoleId) &&
//                Objects.equals(users, userRoles.users) &&
//                Objects.equals(roles, userRoles.roles);
//        return ;
//    }
//
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(users, roles);
//    }



}
