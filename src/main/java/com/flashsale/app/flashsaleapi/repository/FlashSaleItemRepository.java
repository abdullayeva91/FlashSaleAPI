package com.flashsale.app.flashsaleapi.repository;

import com.flashsale.app.flashsaleapi.model.FlashSaleItem;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface FlashSaleItemRepository extends JpaRepository<FlashSaleItem, Long> {
    List<FlashSaleItem> findByFlashSaleId(Long flashSaleId);

    List<FlashSaleItem> findAllByFlashSaleId(Long flashSaleId);
}
