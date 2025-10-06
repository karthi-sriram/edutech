package com.example.edu_tech.repo;
import com.example.edu_tech.model.District;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DistrictRepo extends JpaRepository<District,Long> {

    @Query("SELECT dsrt FROM District dsrt WHERE dsrt.state.stateId = :stateId")
    List<District> findAllDistrictByStateId(@Param("stateId") Long stateId);

}


