package com.example.Warehourse.dto.request;

import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

/**
 * DTO for {@link WarehouseEntity}
 */
@Value
public class WarehouseRequest {
    @NotNull
    String name;
    String description;
    boolean isActive;
}