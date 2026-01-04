package com.example.Warehourse.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
public class UserResponse {

    private Long id;
    private String login;
    private Integer roleId;
    private Boolean active;
    private LocalDateTime createdAt;
}


