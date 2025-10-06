package com.example.edu_tech.repo;

import com.example.edu_tech.model.DistrictAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistrictAdminRepo extends JpaRepository<DistrictAdmin,Long> {
}
