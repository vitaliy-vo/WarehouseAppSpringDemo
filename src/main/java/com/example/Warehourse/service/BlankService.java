package com.example.Warehourse.service;

import com.example.Warehourse.dal.repository.BlankEntityRepository;
import com.example.Warehourse.infrastructure.entity.BlankEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class BlankService {

    private BlankEntityRepository blankEntityRepository;
    @Autowired
    public BlankService(BlankEntityRepository blankEntityRepository){
        this.blankEntityRepository=blankEntityRepository;
    }
    public BlankEntity createBlank(BlankEntity blankEntity){
        return blankEntityRepository.save(blankEntity);
    }

    public BlankEntity updateBlank(BlankEntity blankEntity){
        // Используем стандартный метод save() для обновления сущности
        return blankEntityRepository.save(blankEntity);
    }

    public BlankEntity getBlankById(Long id){

        return blankEntityRepository.getBlankEntityById(id);
    }
   public BlankEntity getBlankEntityByNameValue(String value){
      return   blankEntityRepository.getBlankEntityByNameValue(value);
    }
    public List<BlankEntity> getActiveBlank(){
        return   blankEntityRepository.getBlankEntitiesByIsActive(true);
    }
    public List<BlankEntity> getinActiveBlank(){
        return   blankEntityRepository.getBlankEntitiesByIsActive(false);
    }



}
