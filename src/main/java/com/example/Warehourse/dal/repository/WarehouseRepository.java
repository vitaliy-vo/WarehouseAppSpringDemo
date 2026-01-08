package com.example.Warehourse.dal.repository;

import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface WarehouseRepository extends JpaRepository<WarehouseEntity, Long> {

    @Override
    List<WarehouseEntity> findAll();

    @Query("select count(w) from WarehouseEntity w where w.isActive = true")
    long getActive();


    WarehouseEntity findWarehouseEntitiesById(Long id);
}