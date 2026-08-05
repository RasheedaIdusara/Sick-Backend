package lk.rasheeda.sick.service;

import lk.rasheeda.sick.dto.RegisterRequestDTO;
import lk.rasheeda.sick.entity.User;
import lk.rasheeda.sick.mapper.UserMapper;
import lk.rasheeda.sick.repository.UserRepository;

public class UserService {

    UserMapper userMapper = new UserMapper();

    private UserRepository userRepository = new UserRepository();

    public void Register(RegisterRequestDTO registerRequestDTO) {
        User user = userMapper.toEntity(registerRequestDTO);
        userRepository.save(user);
    }


}
