package com.flashsale.app.flashsaleapi.mapper;

import com.flashsale.app.flashsaleapi.dto.ProductRequestDto;
import com.flashsale.app.flashsaleapi.dto.ProductResponseDto;
import com.flashsale.app.flashsaleapi.model.Product;
import org.mapstruct.Mapper;

@Mapper
public interface ProductMapper {


    Product toEntity(ProductRequestDto productDto);
    ProductResponseDto toDto (Product product);
}
