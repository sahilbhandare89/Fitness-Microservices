package com.fitness.userservice.services;

import com.fitness.userservice.dto.UserRequestdto;
import com.fitness.userservice.dto.UserResponsedto;
import com.fitness.userservice.entity.User;
import com.fitness.userservice.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public UserResponsedto registerUser(UserRequestdto userRequestdto) {

        if (userRepo.findByEmail(userRequestdto.getEmail()) != null) {

            User exestUser = userRepo.findByEmail(userRequestdto.getEmail());

            UserResponsedto userResponsedto = new UserResponsedto();
            userResponsedto.setId(exestUser.getId());
            userResponsedto.setEmail(exestUser.getEmail());
            userResponsedto.setFirstName(exestUser.getFirstName());
            userResponsedto.setLastName(exestUser.getLastName());
            userResponsedto.setPhoneNumber(exestUser.getPhoneNumber());
            userResponsedto.setCreatedAt(exestUser.getCreatedAt());
            return userResponsedto;

        }

        User user = new User();
        user.setEmail(userRequestdto.getEmail());
        user.setPassword(userRequestdto.getPassword());
        user.setFirstName(userRequestdto.getFirstName());
        user.setLastName(userRequestdto.getLastName());
        user.setPhoneNumber(userRequestdto.getPhoneNumber());
        user.setKeyclockId(userRequestdto.getKeyclockId()); // ← ADD THIS LINE


        User savedUser = userRepo.save(user);

        UserResponsedto userResponsedto = new UserResponsedto();
        userResponsedto.setId(savedUser.getId());
        userResponsedto.setEmail(savedUser.getEmail());
        userResponsedto.setFirstName(savedUser.getFirstName());
        userResponsedto.setLastName(savedUser.getLastName());
        userResponsedto.setPhoneNumber(savedUser.getPhoneNumber());
        userResponsedto.setCreatedAt(savedUser.getCreatedAt());
        return userResponsedto;
    }


    public List<UserResponsedto> getAllUsers() {

        List<User> users = userRepo.findAll();

        return users.stream()
                .map(this::userResponsedto)
                .toList();
    }

    public UserResponsedto userResponsedto(User user) {
        UserResponsedto userResponsedto = new UserResponsedto();
        userResponsedto.setId(user.getId());
        userResponsedto.setEmail(user.getEmail());
        userResponsedto.setFirstName(user.getFirstName());
        userResponsedto.setLastName(user.getLastName());
        userResponsedto.setPhoneNumber(user.getPhoneNumber());
        userResponsedto.setCreatedAt(user.getCreatedAt());
        return userResponsedto;
    }

    public Boolean validateUser(String userid) {
        return userRepo.existsBykeyclockId(userid);
    }
}
