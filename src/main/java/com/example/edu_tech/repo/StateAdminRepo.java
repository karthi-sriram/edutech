package com.example.edu_tech.repo;

import com.example.edu_tech.model.StateAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StateAdminRepo extends JpaRepository<StateAdmin,Long> {

}
