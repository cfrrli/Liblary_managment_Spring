package com.example.liblary_menagment.service;

import com.example.liblary_menagment.dto.UserDto;
import com.example.liblary_menagment.dto.UserDtoIU;
import com.example.liblary_menagment.entity.User;
import com.example.liblary_menagment.enums.Role;
import com.example.liblary_menagment.exception.exceptions.NoUsersFoundException;
import com.example.liblary_menagment.exception.exceptions.UserNotFoundException;
import com.example.liblary_menagment.exception.exceptions.UsernameAlreadyTakenException;
import com.example.liblary_menagment.mapper.UserMapper;
import com.example.liblary_menagment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public List<UserDto> getAll() {
        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new NoUsersFoundException("users not found");  // db bosdu NoUsersFoundException
        } else {
            List<UserDto> userDtoList = users.stream().map(userMapper::userToDto).toList();
            return userDtoList;
        }

    }

    public UserDto getById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found")); // bu id ile user yoxdu   UserNotFoundException

        UserDto dto = userMapper.userToDto(user);
        return dto;

    }

    public void addUser(UserDtoIU dtoIU) {
        if (userRepository.existsByUsername(dtoIU.getUsername())) {
            throw new UsernameAlreadyTakenException("username already taken, change another one");   // bu username islenilib  UsernameAlreadyTakenException
        }

        User user = userMapper.dtoIuToUser(dtoIU);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public void uptadeUser(UserDtoIU dtoIU, Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found")); //TODO user tapilmadi   UserNotFoundException

        if (userRepository.existsByUsername(dtoIU.getUsername())) {
            throw new UsernameAlreadyTakenException("username already taken, change another one");   // bu username islenilib   UsernameAlreadyTakenException
        } else if  (dtoIU.getUsername() != null && !dtoIU.getUsername().isBlank()) {
            user.setUsername(dtoIU.getUsername());
        }

        if (dtoIU.getEmail() != null && !dtoIU.getEmail().isBlank()) {
            user.setEmail(dtoIU.getEmail());
        }
        if (dtoIU.getPassword() != null && !dtoIU.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dtoIU.getPassword()));
        }



        userRepository.save(user);

    }

    public UserDto register (UserDtoIU dtoIU) {
        if (userRepository.existsByUsername(dtoIU.getUsername())) {
            throw new UsernameAlreadyTakenException("username already taken, change another one"); // username islenib   UsernameAlreadyTakenException
        }

        User user = userMapper.dtoIuToUser(dtoIU);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(dtoIU.getPassword()));
        userRepository.save(user);
        UserDto userDto = userMapper.userToDto(user);
        return userDto;
    }


    public UserDto makeAdmin(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found"));
        user.setRole(Role.ADMIN);
        userRepository.save(user);

        UserDto dto = userMapper.userToDto(user);
        return dto;
    }
}
