package com.jobportal.website.serviceimpl;

import com.jobportal.website.dto.UserDto;
import com.jobportal.website.model.Role;
import com.jobportal.website.model.User;
import com.jobportal.website.repository.UserRepository;
import com.jobportal.website.security.JWTService;
import com.jobportal.website.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceimpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTService jWTService;

    private UserDto mapToDto(User user) {

        UserDto dto = new UserDto();

        dto.setId(user.getId());

        dto.setName(user.getName());

        dto.setEmail(user.getEmail());

        dto.setRole(
                user.getRole().name()
        );

        return dto;
    }

    @Override
    public List<UserDto> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()

                .map(this::mapToDto)

                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long id) {

        User user = userRepository.findById(id)

                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return mapToDto(user);
    }

    @Override
    public UserDto updateUser(
            Long id,
            UserDto userDto
    ) {

        User user = userRepository.findById(id)

                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setName(userDto.getName());

        user.setEmail(userDto.getEmail());

        user.setRole(
                Role.valueOf(
                        userDto.getRole().toUpperCase()
                )
        );

        userRepository.save(user);

        return mapToDto(user);
    }

    @Override
    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }

    @Override
    public UserDto getCurrentUser(String authHeader) {

        String token = authHeader.substring(7);

        String email =
                jWTService.extractUsername(token);

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return mapToDto(user);
    }
}