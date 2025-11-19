package com.flashsale.app.flashsaleapi.controller;

import com.flashsale.app.flashsaleapi.dto.FlashSaleRequestDto;
import com.flashsale.app.flashsaleapi.dto.FlashSaleResponseDto;
import com.flashsale.app.flashsaleapi.exception.FlashSaleNotFoundException;
import com.flashsale.app.flashsaleapi.service.FlashSaleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flash-sales")
public class FlashSaleController {
    private final FlashSaleService flashSaleService;

    public FlashSaleController(FlashSaleService flashSaleService) {
        this.flashSaleService = flashSaleService;
    }

    @GetMapping
    public ResponseEntity<List<FlashSaleResponseDto>> getAllFlashSales() {
        List<FlashSaleResponseDto> response = flashSaleService.getAllFlashSales();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlashSaleResponseDto> getFlashSaleById(@PathVariable Long id) throws FlashSaleNotFoundException {
        FlashSaleResponseDto response = flashSaleService.getFlashSaleDtoById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<FlashSaleResponseDto> createFlashSale(@Valid @RequestBody FlashSaleRequestDto dto) {
        FlashSaleResponseDto response = flashSaleService.createFlashSale(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlashSaleResponseDto> updateFlashSale(@PathVariable Long id, @Valid @RequestBody FlashSaleRequestDto dto) throws FlashSaleNotFoundException {
        FlashSaleResponseDto response = flashSaleService.updateFlashSale(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlashSale(@PathVariable Long id) throws FlashSaleNotFoundException {
        flashSaleService.deleteFlashSale(id);
        return ResponseEntity.noContent().build();
    }
}

