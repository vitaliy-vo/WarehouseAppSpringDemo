package com.example.Warehourse.dto;

import com.example.Warehourse.infrastructure.entity.WarehouseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class BlankDto {

    private Long id;
    private String nameValue;
    private String photo;
    private WarehouseEntity warehousesId;
    private boolean isActive;

}
