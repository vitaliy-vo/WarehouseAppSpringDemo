package com.example.Warehourse.mapper;


import com.example.Warehourse.dto.BlankDto;
import com.example.Warehourse.dal.repository.entity.BlankEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BlankMapper {

    BlankEntity toBlankEntity(BlankDto blank);

    BlankDto toBlankDTO(BlankEntity blank);

    List<BlankEntity> toBlankEntityList(List<BlankDto> blanks);
    List<BlankDto> toBlankDTOList(List<BlankEntity> blanks);
}
