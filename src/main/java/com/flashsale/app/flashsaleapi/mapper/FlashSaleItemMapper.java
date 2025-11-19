package com.flashsale.app.flashsaleapi.mapper;

import com.flashsale.app.flashsaleapi.dto.FlashSaleItemRequestDto;
import com.flashsale.app.flashsaleapi.dto.FlashSaleItemsResponseDto;
import com.flashsale.app.flashsaleapi.model.FlashSaleItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FlashSaleItemMapper {

    FlashSaleItem toEntity(FlashSaleItemRequestDto itemRequestDto);
    FlashSaleItemsResponseDto toDto(FlashSaleItem flashSaleItem);
}
