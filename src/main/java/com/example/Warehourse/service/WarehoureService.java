package com.example.Warehourse.service;

import com.example.Warehourse.dal.repository.WarehouseRepository;
import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehoureService {

    private WarehouseRepository warehouseRepository;
    @Autowired
    public WarehoureService(WarehouseRepository warehouseRepository){
        this.warehouseRepository=warehouseRepository;
    }

    public WarehouseEntity getWarehouseEntityById(Long id){
        return warehouseRepository.findWarehouseEntitiesById(id);
    }

    public WarehouseEntity createWarehouse(WarehouseEntity warehouseEntity){
        return warehouseRepository.save(warehouseEntity);
    }

    public WarehouseEntity updateWarehouse(WarehouseEntity warehouseEntity){
        return warehouseRepository.save(warehouseEntity);
    }

    public List<WarehouseEntity> getAllWarehouses(){
        return warehouseRepository.findAll();
    }

    public List<WarehouseEntity> getAllActiveWarehouses(){
        return getAllWarehouses().stream()
                .filter(WarehouseEntity::isActive)
                .toList();
    }

    public WarehouseEntity setInActiveWarehours(WarehouseEntity warehouseEntity){
        warehouseEntity.setActive(false);
        return warehouseRepository.save(warehouseEntity);
    }


}
