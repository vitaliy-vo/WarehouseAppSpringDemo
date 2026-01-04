package com.example.Warehourse.dal.repository;

import com.example.Warehourse.infrastructure.entity.BlankEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BlankEntityRepository extends JpaRepository<BlankEntity, Long> {
    @Override
    List<BlankEntity> findAll();
    BlankEntity getBlankEntityById(Long id);
    BlankEntity getBlankEntityByNameValue(String nameValue);
    List<BlankEntity>  getBlankEntitiesByIsActive(boolean isActive);

}