package com.example.Warehourse.mapper;

import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
import com.example.Warehourse.dto.request.WarehouseRequest;
import com.example.Warehourse.dto.response.WarehouseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WarehoureMapper {
    WarehouseResponse toWarehoureEntityDTO(WarehouseEntity warehouseEntity);

    WarehouseEntity toWarehoureEntity(WarehouseResponse warehouseResponse);

    List<WarehouseResponse> toListWarehouseEntityDto(List<WarehouseEntity> warehouseEntities);

    List<WarehouseEntity> toListWarehouseEntity(List<WarehouseResponse> warehouseResponses);

    WarehouseEntity toEntity(WarehouseRequest warehouseRequest);

    WarehouseRequest toWarehouseEntityDto(WarehouseEntity warehouseEntity);

    WarehouseEntity updateWithNull(WarehouseRequest warehouseRequest, @MappingTarget WarehouseEntity warehouseEntity);
}
