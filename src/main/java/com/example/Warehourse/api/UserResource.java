package com.example.Warehourse.api;

import com.example.Warehourse.dto.request.UserRequest;
import com.example.Warehourse.dto.response.UserResponse;
import com.example.Warehourse.mapper.UserMapper;
import com.example.Warehourse.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserResource {

    private final UserService userService;
    private final UserMapper userMapper;


    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        var entity = userService.createUser(userMapper.toUserEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userMapper.toUserResponce(entity));
    }


    @GetMapping("/active")
    public ResponseEntity<List<UserResponse>> getActiveUsers() {
        var entities = userService.getAllActiveUsers();
        var responses = entities.stream()
                .map(userMapper::toUserResponce)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }


    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        var entities = userService.getAllUsers();
        var responses = entities.stream()
                .map(userMapper::toUserResponce)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }


    @GetMapping("/{login}")
    public ResponseEntity<UserResponse> getUserByLogin(@PathVariable String login) {
        return userService.getUserByLogin(login)
                .map(userMapper::toUserResponce)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}


