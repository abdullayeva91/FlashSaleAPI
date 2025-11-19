package com.flashsale.app.flashsaleapi.service;

import com.flashsale.app.flashsaleapi.dto.ProductRequestDto;
import com.flashsale.app.flashsaleapi.dto.ProductResponseDto;
import com.flashsale.app.flashsaleapi.exception.ProductNotFoundException;
import com.flashsale.app.flashsaleapi.mapper.ProductMapper;
import com.flashsale.app.flashsaleapi.model.Product;
import com.flashsale.app.flashsaleapi.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    public Product getProductById(Long productId) throws ProductNotFoundException {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + productId + " not found."));
    }

    public ProductResponseDto getProductDtoById(Long productId) throws ProductNotFoundException {
        Product product = getProductById(productId);
        return productMapper.toDto(product);
    }

    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Product product = productMapper.toEntity(dto);
        Product savedProduct = productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Transactional
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) throws ProductNotFoundException {
        Product existingProduct = getProductById(id);
        existingProduct.setName(dto.getName());
        existingProduct.setDescription(dto.getDescription());
        existingProduct.setPrice(dto.getPrice());
        existingProduct.setInitialStock(dto.getInitialStock());

        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toDto(updatedProduct);
    }

    public void deleteProduct(Long id) throws ProductNotFoundException {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Product with ID " + id + " not found.");
        }
        productRepository.deleteById(id);
    }


    @Transactional
    public void increaseStock(Long productId, Integer quantity) throws ProductNotFoundException {
        Product product = getProductById(productId);
        product.setInitialStock(product.getInitialStock() + quantity);
        productRepository.save(product);
    }

    @Transactional
    public void decreaseStock(Long productId, Integer quantity) throws ProductNotFoundException {
        Product product = getProductById(productId);
        product.setInitialStock(product.getInitialStock() - quantity);
        productRepository.save(product);
    }
}