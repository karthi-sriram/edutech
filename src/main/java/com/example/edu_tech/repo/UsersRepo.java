package com.example.edu_tech.repo;
import com.example.edu_tech.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends JpaRepository<Users,Long> {

    Users findByUserName(String UserName);
    Users findByEmail(String email);


}
