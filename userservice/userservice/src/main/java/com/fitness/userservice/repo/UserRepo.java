package com.fitness.userservice.repo;

import com.fitness.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

        User findByEmail(String email);

        Boolean existsBykeyclockId(String intExact);
}
