package com.flashsale.app.flashsaleapi.mapper;

import com.flashsale.app.flashsaleapi.dto.OrderRequestDto;
import com.flashsale.app.flashsaleapi.dto.OrderResponseDto;
import com.flashsale.app.flashsaleapi.model.Order;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order toEntity (OrderRequestDto orderDto);
    OrderResponseDto toDto(Order order);
}
