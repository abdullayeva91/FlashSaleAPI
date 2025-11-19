package com.flashsale.app.flashsaleapi.mapper;

import com.flashsale.app.flashsaleapi.dto.FlashSaleRequestDto;
import com.flashsale.app.flashsaleapi.dto.FlashSaleResponseDto;
import com.flashsale.app.flashsaleapi.model.FlashSale;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FlashSaleMapper {

    FlashSale toEntity(FlashSaleRequestDto flashSaleDto);
    FlashSaleResponseDto toDto (FlashSale flashSale);
}
