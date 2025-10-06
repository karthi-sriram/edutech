package com.example.edu_tech.repo;
import com.example.edu_tech.model.District;
import com.example.edu_tech.model.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolRepo extends JpaRepository<School,Long> {

    @Query("Select s From School  s Where s.district.districtId=:districtId")
    List<School> findAllSchoolByDistrictId(@Param("districtId")Long districtId);

}

