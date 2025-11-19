package com.flashsale.app.flashsaleapi.repository;

import com.flashsale.app.flashsaleapi.model.FlashSale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlashSaleRepository extends JpaRepository<FlashSale, Long> {
}
