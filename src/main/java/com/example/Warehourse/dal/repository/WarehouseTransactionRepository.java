package com.example.Warehourse.dal.repository;

import com.example.Warehourse.dal.repository.entity.WarehouseTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface WarehouseTransactionRepository extends JpaRepository<WarehouseTransactionEntity, Long> {
    @Override
    List<WarehouseTransactionEntity> findAll();

    List<WarehouseTransactionEntity> findByDateTransaction(LocalDateTime dateTransaction);

    List<WarehouseTransactionEntity> findByTypeId_OperationType(String operationType);



}