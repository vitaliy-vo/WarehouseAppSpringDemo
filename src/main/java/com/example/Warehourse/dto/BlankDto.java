package com.example.Warehourse.dto;

import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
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
