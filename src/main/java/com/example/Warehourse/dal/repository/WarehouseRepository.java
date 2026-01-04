package com.example.Warehourse.dal.repository;

import com.example.Warehourse.infrastructure.entity.WarehouseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WarehouseRepository extends JpaRepository<WarehouseEntity, Long> {

    @Override
    List<WarehouseEntity> findAll();

    @Query("select count(w) from WarehouseEntity w where w.isActive = true")
    long getActive();


}