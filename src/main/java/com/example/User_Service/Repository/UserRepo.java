package com.example.User_Service.Repository;

import com.example.User_Service.Entity.User_Det;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User_Det , Long> {
}
