package com.example.edu_tech.repo;

import com.example.edu_tech.model.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StateRepo extends JpaRepository<State,Long> {
}
