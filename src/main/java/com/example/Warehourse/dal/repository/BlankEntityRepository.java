package com.example.Warehourse.dal.repository;

import com.example.Warehourse.dal.repository.entity.BlankEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BlankEntityRepository extends JpaRepository<BlankEntity, Long> {
    @Override
    List<BlankEntity> findAll();
    BlankEntity getBlankEntityById(Long id);
    BlankEntity getBlankEntityByNameValue(String nameValue);
    List<BlankEntity>  getBlankEntitiesByIsActive(boolean isActive);

}