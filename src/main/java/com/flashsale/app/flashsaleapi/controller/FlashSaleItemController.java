package com.flashsale.app.flashsaleapi.controller;

import com.flashsale.app.flashsaleapi.dto.FlashSaleItemRequestDto;
import com.flashsale.app.flashsaleapi.dto.FlashSaleItemsResponseDto;
import com.flashsale.app.flashsaleapi.exception.FlashSaleNotFoundException;
import com.flashsale.app.flashsaleapi.exception.ProductNotFoundException;
import com.flashsale.app.flashsaleapi.service.FlashSaleItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flash-sale-items")
public class FlashSaleItemController {
    private final FlashSaleItemService itemService;

    public FlashSaleItemController(FlashSaleItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/sale/{flashSaleId}")
    public ResponseEntity<List<FlashSaleItemsResponseDto>> getItemsByFlashSale(@PathVariable Long flashSaleId) throws FlashSaleNotFoundException {
        List<FlashSaleItemsResponseDto> response = itemService.getItemsByFlashSale(flashSaleId);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<FlashSaleItemsResponseDto> createItem(@Valid @RequestBody FlashSaleItemRequestDto dto)
            throws ProductNotFoundException, FlashSaleNotFoundException {
        FlashSaleItemsResponseDto response = itemService.createItem(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlashSaleItemsResponseDto> updateItem(@PathVariable Long id, @Valid @RequestBody FlashSaleItemRequestDto dto) throws FlashSaleNotFoundException {
        FlashSaleItemsResponseDto response = itemService.updateItem(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) throws FlashSaleNotFoundException {
        itemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}

