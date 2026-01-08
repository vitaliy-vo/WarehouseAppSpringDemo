package com.example.Warehourse.dal.repository.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class AbstractEntity {

    @CreatedDate
    private LocalDateTime createdAt=LocalDateTime.now();
}
