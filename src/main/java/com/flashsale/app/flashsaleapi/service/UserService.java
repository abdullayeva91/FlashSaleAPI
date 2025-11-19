package com.flashsale.app.flashsaleapi.service;

import com.flashsale.app.flashsaleapi.dto.UserRequestDto;
import com.flashsale.app.flashsaleapi.dto.UserResponseDto;
import com.flashsale.app.flashsaleapi.exception.UserNotFoundException;
import com.flashsale.app.flashsaleapi.mapper.UserMapper;
import com.flashsale.app.flashsaleapi.model.User;
import com.flashsale.app.flashsaleapi.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponseDto createUser(UserRequestDto dto) {
        User user = userMapper.toEntity(dto);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    public User getUserById(Long userId) throws UserNotFoundException {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with ID " + userId + " not found."));
    }

    public void checkIfUserExists(Long userId) throws UserNotFoundException {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User with ID " + userId + " not found.");
        }
    }

    public UserResponseDto getUserDtoById(Long userId) throws UserNotFoundException {
        User user = getUserById(userId);
        return userMapper.toDto(user);
    }

    public void deleteUser(Long userId) throws UserNotFoundException {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User with ID " + userId + " not found.");
        }
        userRepository.deleteById(userId);
    }
}