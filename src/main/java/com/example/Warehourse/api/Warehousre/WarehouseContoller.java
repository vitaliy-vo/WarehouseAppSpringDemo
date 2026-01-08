package com.example.Warehourse.api.Warehousre;

import com.example.Warehourse.dal.repository.entity.BlankEntity;
import com.example.Warehourse.dal.repository.entity.WarehouseEntity;
import com.example.Warehourse.dto.BlankDto;
import com.example.Warehourse.dto.request.WarehouseRequest;
import com.example.Warehourse.dto.response.WarehouseResponse;
import com.example.Warehourse.mapper.WarehoureMapper;
import com.example.Warehourse.service.WarehoureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/warehouse")
@RequiredArgsConstructor
public class WarehouseContoller {

    private WarehoureService warehoureService;
    private WarehoureMapper warehoureMapper;

    @Autowired
    private WarehouseContoller(WarehoureService warehoureService, WarehoureMapper warehoureMapper){
        this.warehoureService=warehoureService;
        this.warehoureMapper=warehoureMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseRequest> getWarehouseById(@PathVariable Long id){
       WarehouseEntity warehouseEntity=warehoureService.getWarehouseEntityById(id);
        return ResponseEntity.ok(warehoureMapper.toWarehouseEntityDto(warehouseEntity));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity createWarehouse(@Valid @RequestBody WarehouseResponse warehouseResponse) {
        WarehouseEntity entity = warehoureMapper.toWarehoureEntity(warehouseResponse);
        WarehouseEntity saved = warehoureService.createWarehouse(entity);
        return ResponseEntity.ok(warehoureMapper.toWarehouseEntityDto(saved));
    }
}
