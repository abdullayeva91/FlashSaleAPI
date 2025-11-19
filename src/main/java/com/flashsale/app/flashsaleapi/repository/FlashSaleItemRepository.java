package com.flashsale.app.flashsaleapi.repository;

import com.flashsale.app.flashsaleapi.model.FlashSaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlashSaleItemRepository extends JpaRepository<FlashSaleItem, Long> {
    List<FlashSaleItem> findByFlashSale_Id(Long flashSaleId);
}
