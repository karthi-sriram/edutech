package com.example.edu_tech.repo;

import com.example.edu_tech.model.SchoolAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolAdminRepo extends JpaRepository<SchoolAdmin,Long> {
}
