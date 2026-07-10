package com.lns.inventory.service;

import com.lns.inventory.dto.request.InventoryAdjustmentRequestDTO;
import com.lns.inventory.dto.request.InventoryRequestDTO;
import com.lns.inventory.dto.request.InventoryTransactionSearchRequest;
import com.lns.inventory.dto.response.InventoryAlertResponseDTO;
import com.lns.inventory.dto.response.InventoryTransactionResponseDTO;
import com.lns.inventory.entity.InventoryTransaction;
import com.lns.inventory.entity.Product;
import com.lns.inventory.entity.enums.InventoryTransactionType;
import com.lns.inventory.exception.InsufficientStockException;
import com.lns.inventory.exception.ProductNotFoundException;
import com.lns.inventory.exception.StockLimitExceededException;
import com.lns.inventory.mapper.InventoryAlertMapper;
import com.lns.inventory.mapper.InventoryMapper;
import com.lns.inventory.repository.InventoryTransactionRepository;
import com.lns.inventory.repository.ProductRepository;
import com.lns.inventory.specification.InventoryTransactionSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryTransactionRepository inventoryTransactionRepository;

    private InventoryTransaction createTransaction(
            Product product,
            InventoryTransactionType transactionType,
            Integer transactionQuantity,
            Integer previousQuantity,
            Integer newQuantity,
            String remarks) {

        InventoryTransaction transaction = new InventoryTransaction();

        transaction.setProduct(product);
        transaction.setTransactionType(transactionType);
        transaction.setQuantity(transactionQuantity);
        transaction.setPreviousQuantity(previousQuantity);
        transaction.setNewQuantity(newQuantity);
        transaction.setRemarks(remarks);
        transaction.setTransactionDate(LocalDateTime.now());

        return inventoryTransactionRepository.save(transaction);
    }

    private Product getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    private void validateMaxStock(Product product,
                                  Integer newQuantity) {
        if (product.getMaxStock() != null &&
                newQuantity > product.getMaxStock()) {
            throw new StockLimitExceededException(
                    product.getName(),
                    product.getMaxStock(),
                    newQuantity);
        }
    }

    private void validateAvailableStock(Product product,
                                        Integer requestedQuantity) {

        if (product.getQuantity() < requestedQuantity) {

            throw new InsufficientStockException(
                    product.getName(),
                    product.getQuantity(),
                    requestedQuantity);
        }
    }

    @Transactional
    public InventoryTransactionResponseDTO stockIn(
            InventoryRequestDTO request) {
        Product product = getProduct(request.getProductId());
        int previousQuantity = product.getQuantity();
        int newQuantity = previousQuantity + request.getQuantity();
        validateMaxStock(product, newQuantity);
        product.setQuantity(newQuantity);
        productRepository.save(product);
        InventoryTransaction transaction = createTransaction(
                product,
                InventoryTransactionType.STOCK_IN,
                request.getQuantity(),
                previousQuantity,
                newQuantity,
                request.getRemarks());
        return InventoryMapper.toResponseDTO(transaction);
    }

    @Transactional
    public InventoryTransactionResponseDTO stockOut(InventoryRequestDTO request) {
        Product product = getProduct(request.getProductId());
        int previousQuantity = product.getQuantity();
        validateAvailableStock(product, request.getQuantity());
        int newQuantity = previousQuantity - request.getQuantity();
        validateMaxStock(product, newQuantity);
        product.setQuantity(newQuantity);
        productRepository.save(product);
        InventoryTransaction transaction = createTransaction(
                product,
                InventoryTransactionType.STOCK_OUT,
                request.getQuantity(),
                previousQuantity,
                newQuantity,
                request.getRemarks());

        return InventoryMapper.toResponseDTO(transaction);
    }

    @Transactional
    public InventoryTransactionResponseDTO adjustStock(
            InventoryAdjustmentRequestDTO request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(request.getProductId()));
        int previousQuantity = product.getQuantity();
        int newQuantity = request.getNewQuantity();
        int adjustedQuantity = Math.abs(newQuantity - previousQuantity);
        product.setQuantity(newQuantity);
        productRepository.save(product);
        InventoryTransaction transaction = createTransaction(
                product,
                InventoryTransactionType.ADJUSTMENT,
                adjustedQuantity,
                previousQuantity,
                newQuantity,
                request.getRemarks());
        inventoryTransactionRepository.save(transaction);
        return InventoryMapper.toResponseDTO(transaction);
    }

    public Page<InventoryTransactionResponseDTO> getTransactions(
            InventoryTransactionSearchRequest request) {

        Sort sort = request.getDirection().equalsIgnoreCase("desc")
                ? Sort.by(request.getSortBy()).descending()
                : Sort.by(request.getSortBy()).ascending();

        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize(),
                sort);

        Specification<InventoryTransaction> specification =
                Specification.unrestricted();

        if (request.getProductId() != null) {
            specification = specification.and(
                    InventoryTransactionSpecification.hasProduct(
                            request.getProductId()));
        }

        if (request.getTransactionType() != null) {
            specification = specification.and(
                    InventoryTransactionSpecification.hasTransactionType(
                            request.getTransactionType()));
        }

        if (request.getFromDate() != null) {
            specification = specification.and(
                    InventoryTransactionSpecification.fromDate(
                            request.getFromDate().atStartOfDay()));
        }

        if (request.getToDate() != null) {
            specification = specification.and(
                    InventoryTransactionSpecification.toDate(
                            request.getToDate().atTime(23, 59, 59)));
        }

        return inventoryTransactionRepository
                .findAll(specification, pageable)
                .map(InventoryMapper::toResponseDTO);
    }

    public List<InventoryAlertResponseDTO> getLowStockProducts() {

        return productRepository.findLowStockProducts()
                .stream()
                .map(product ->
                        InventoryAlertMapper.toResponseDTO(
                                product,
                                "LOW_STOCK"))
                .toList();
    }

    public List<InventoryAlertResponseDTO> getOutOfStockProducts() {

        return productRepository.findByQuantity(0)
                .stream()
                .map(product ->
                        InventoryAlertMapper.toResponseDTO(
                                product,
                                "OUT_OF_STOCK"))
                .toList();
    }

    public List<InventoryAlertResponseDTO> getNearMaxStockProducts() {

        return productRepository.findNearMaxStockProducts()
                .stream()
                .map(product ->
                        InventoryAlertMapper.toResponseDTO(
                                product,
                                "NEAR_MAX_STOCK"))
                .toList();
    }
}
