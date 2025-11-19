package com.flashsale.app.flashsaleapi.controller;

import com.flashsale.app.flashsaleapi.dto.UserRequestDto;
import com.flashsale.app.flashsaleapi.dto.UserResponseDto;
import com.flashsale.app.flashsaleapi.exception.UserNotFoundException;
import com.flashsale.app.flashsaleapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

        private final UserService userService;

        public UserController(UserService userService) {
            this.userService = userService;
        }

        @PostMapping
        public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto dto) {
            UserResponseDto response = userService.createUser(dto);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) throws UserNotFoundException {
            UserResponseDto response = userService.getUserDtoById(id);
            return ResponseEntity.ok(response);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteUser(@PathVariable Long id) throws UserNotFoundException {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        }
    }

