package com.smart.smartcontactmanager.repo;

import com.smart.smartcontactmanager.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Integer> {
    @Query("select u from User u e where u.email = : email") //Query for dynamic email
     User getUserByUserName(@Param("email") String email);
}
