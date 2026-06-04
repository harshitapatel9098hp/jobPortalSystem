package com.jobportal.website.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.jobportal.website.dto.UserDto;
import com.jobportal.website.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")

@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    /* GET ALL USERS */

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {

        return ResponseEntity.ok(
                userService.getAllUsers()
        );
    }


    /* GET USER BY ID */

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getUserById(id)
        );
    }
}