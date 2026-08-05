package lk.rasheeda.sick.mapper;

import lk.rasheeda.sick.dto.RegisterRequestDTO;
import lk.rasheeda.sick.entity.User;

import java.time.LocalDateTime;

public class UserMapper {

    public User toEntity(RegisterRequestDTO dto) {

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        user.setRole("USER");
        user.getCreatedAt(LocalDateTime.now());


        return user;
    }

}
