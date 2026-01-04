package com.example.Warehourse.api;

import com.example.Warehourse.dto.BlankDto;
import com.example.Warehourse.infrastructure.entity.BlankEntity;
import com.example.Warehourse.mapper.BlankMapper;
import com.example.Warehourse.service.BlankService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/blanks")
@RequiredArgsConstructor
public class BlankController {

    private BlankService blankService;
    private BlankMapper blankMapper;

    @Autowired
    public BlankController(BlankService blankService, BlankMapper blankMapper){
        this.blankService=blankService;
        this.blankMapper=blankMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlankDto> getBlankById(@PathVariable Long id) {
        BlankEntity entity = blankService.getBlankById(id);
        return ResponseEntity.ok(blankMapper.toBlankDTO(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlankDto> updateBlank(
            @PathVariable Long id,
            @Valid @RequestBody BlankDto blankDto) {


        if (!id.equals(blankDto.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID mismatch");
        }

        BlankEntity updated = blankService.updateBlank(blankMapper.toBlankEntity(blankDto));
        return ResponseEntity.ok(blankMapper.toBlankDTO(updated));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlankDto createBlank(@Valid @RequestBody BlankDto blankDto) {
        BlankEntity entity = blankMapper.toBlankEntity(blankDto);
        BlankEntity saved = blankService.createBlank(entity);
        return blankMapper.toBlankDTO(saved);
    }

    @GetMapping("/by-name/{nameValue}")
    public ResponseEntity<BlankDto> getBlankByName(@PathVariable String nameValue) {
        BlankEntity entity = blankService.getBlankEntityByNameValue(nameValue);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(blankMapper.toBlankDTO(entity));
    }
    @GetMapping("/inactive")
    public List<BlankDto> getInactiveBlanks() {
        var temp=blankService.getinActiveBlank();
        var result=blankMapper.toBlankDTOList(temp);
        return result;
    }

    @GetMapping("/active")
    public List<BlankDto> getactiveBlanks() {
        var temp= blankService.getinActiveBlank();
        var result=blankMapper.toBlankDTOList(temp);
        return result;
    }


}
