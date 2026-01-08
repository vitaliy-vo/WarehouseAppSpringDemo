package com.example.Warehourse.dto.response;

import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

/**
 * DTO for {@link WarehouseEntity}
 */
@Value
public class WarehouseResponse {
    Long id;
    @NotNull
    String name;
    String description;
    @NotBlank(message = "Password cannot be blank")
    boolean isActive;
}