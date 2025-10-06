package com.example.edu_tech.repo;
import com.example.edu_tech.model.UserRoles;
import com.example.edu_tech.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepo extends JpaRepository<UserRoles,Long> {

    @Query("Select ur.users from UserRoles ur where ur.roles.roleId=:roleId")
    List<Users>findUsersByRoleId(@Param("roleId") Long roleId);

    @Query("SELECT ur FROM UserRoles ur WHERE ur.users.userId = :userId AND ur.roles.roleId = :roleId")
    Optional<UserRoles> findUserRolesByUserIdAndRoleId(@Param("userId") Long userId, @Param("roleId") Long roleId);




}
