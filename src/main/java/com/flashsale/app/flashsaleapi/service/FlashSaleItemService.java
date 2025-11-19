package com.flashsale.app.flashsaleapi.service;

import com.flashsale.app.flashsaleapi.dto.FlashSaleItemRequestDto;
import com.flashsale.app.flashsaleapi.dto.FlashSaleItemsResponseDto;
import com.flashsale.app.flashsaleapi.exception.FlashSaleNotFoundException;
import com.flashsale.app.flashsaleapi.exception.ProductNotFoundException;
import com.flashsale.app.flashsaleapi.mapper.FlashSaleItemMapper;
import com.flashsale.app.flashsaleapi.model.FlashSale;
import com.flashsale.app.flashsaleapi.model.FlashSaleItem;
import com.flashsale.app.flashsaleapi.model.Product;
import com.flashsale.app.flashsaleapi.repository.FlashSaleItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlashSaleItemService {
    private final FlashSaleItemRepository itemRepository;
    private final FlashSaleItemMapper itemMapper;
    private final ProductService productService;
    private final FlashSaleService flashSaleService;

    public FlashSaleItemService(FlashSaleItemRepository itemRepository, FlashSaleItemMapper itemMapper,
                                ProductService productService, FlashSaleService flashSaleService) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
        this.productService = productService;
        this.flashSaleService = flashSaleService;
    }

    public List<FlashSaleItemsResponseDto> getItemsByFlashSale(Long flashSaleId) throws FlashSaleNotFoundException {
        flashSaleService.checkIfFlashSaleExists(flashSaleId);

        return itemRepository.findAllByFlashSaleId(flashSaleId).stream()
                .map(itemMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public FlashSaleItemsResponseDto createItem(FlashSaleItemRequestDto dto)
            throws ProductNotFoundException, FlashSaleNotFoundException {

        Product product = productService.getProductById(dto.getProductId());
        FlashSale flashSale = flashSaleService.getFlashSaleById(dto.getFlashSaleId());

        FlashSaleItem item = itemMapper.toEntity(dto);
        item.setProduct(product);
        item.setFlashSale(flashSale);

        FlashSaleItem savedItem = itemRepository.save(item);
        return itemMapper.toDto(savedItem);
    }

    @Transactional
    public FlashSaleItemsResponseDto updateItem(Long id, FlashSaleItemRequestDto dto) throws FlashSaleNotFoundException {
        FlashSaleItem existingItem = itemRepository.findById(id)
                .orElseThrow(() -> new FlashSaleNotFoundException("FlashSaleItem with ID " + id + " not found."));

        Product product = productService.getProductById(dto.getProductId());
        FlashSale flashSale = flashSaleService.getFlashSaleById(dto.getFlashSaleId());
        existingItem.setProduct(product);
        existingItem.setFlashSale(flashSale);
        existingItem.setSalePrice(dto.getSalePrice());
        existingItem.setInitialQuantity(dto.getInitialQuantity());

        FlashSaleItem updatedItem = itemRepository.save(existingItem);
        return itemMapper.toDto(updatedItem);
    }

    public void deleteItem(Long id) throws FlashSaleNotFoundException {
        if (!itemRepository.existsById(id)) {
            throw new FlashSaleNotFoundException("FlashSaleItem with ID " + id + " not found.");
        }
        itemRepository.deleteById(id);
    }
}