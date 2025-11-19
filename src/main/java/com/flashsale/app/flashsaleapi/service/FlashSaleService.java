package com.flashsale.app.flashsaleapi.service;

import com.flashsale.app.flashsaleapi.dto.FlashSaleRequestDto;
import com.flashsale.app.flashsaleapi.dto.FlashSaleResponseDto;
import com.flashsale.app.flashsaleapi.exception.FlashSaleNotFoundException;
import com.flashsale.app.flashsaleapi.mapper.FlashSaleMapper;
import com.flashsale.app.flashsaleapi.model.FlashSale;
import com.flashsale.app.flashsaleapi.repository.FlashSaleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlashSaleService {

    private final FlashSaleRepository flashSaleRepository;
    private final FlashSaleMapper flashSaleMapper;

    public FlashSaleService(FlashSaleRepository flashSaleRepository, FlashSaleMapper flashSaleMapper) {
        this.flashSaleRepository = flashSaleRepository;
        this.flashSaleMapper = flashSaleMapper;
    }
    public boolean checkIfFlashSaleExists(Long id) {
        return flashSaleRepository.existsById(id);
    }

    public List<FlashSaleResponseDto> getAllFlashSales() {
        return flashSaleRepository.findAll().stream()
                .map(flashSaleMapper::toDto)
                .collect(Collectors.toList());
    }

    public FlashSale getFlashSaleById(Long id) throws FlashSaleNotFoundException {
        return flashSaleRepository.findById(id)
                .orElseThrow(() -> new FlashSaleNotFoundException("FlashSale with ID " + id + " not found."));
    }

    public FlashSaleResponseDto getFlashSaleDtoById(Long id) throws FlashSaleNotFoundException {
        FlashSale sale = getFlashSaleById(id);
        return flashSaleMapper.toDto(sale);
    }

    public FlashSaleResponseDto createFlashSale(FlashSaleRequestDto dto) {
        FlashSale sale = flashSaleMapper.toEntity(dto);
        FlashSale savedSale = flashSaleRepository.save(sale);
        return flashSaleMapper.toDto(savedSale);
    }

    @Transactional
    public FlashSaleResponseDto updateFlashSale(Long id, FlashSaleRequestDto dto) throws FlashSaleNotFoundException {
        FlashSale existingSale = getFlashSaleById(id);

        existingSale.setName(dto.getName());
        existingSale.setStartTime(dto.getStartTime());
        existingSale.setEndTime(dto.getEndTime());
        existingSale.setTotalItems(dto.getTotalItems());

        FlashSale updatedSale = flashSaleRepository.save(existingSale);
        return flashSaleMapper.toDto(updatedSale);
    }

    public void deleteFlashSale(Long id) throws FlashSaleNotFoundException {
        if (!flashSaleRepository.existsById(id)) {
            throw new FlashSaleNotFoundException("FlashSale with ID " + id + " not found.");
        }
        flashSaleRepository.deleteById(id);
    }
}