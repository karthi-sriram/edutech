package com.example.edu_tech.repo;

import com.example.edu_tech.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import javax.management.relation.Role;
import java.util.List;

@Repository
public interface RolesRepo extends JpaRepository<Roles,Long> {

    Roles findByRoleName(String roleName);

    List<Roles>findAll();
}
