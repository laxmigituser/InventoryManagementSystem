package com.lns.inventory.service;

import com.lns.inventory.dto.request.SupplierRequestDTO;
import com.lns.inventory.dto.request.SupplierSearchRequest;
import com.lns.inventory.dto.response.SupplierResponseDTO;
import com.lns.inventory.entity.Supplier;
import com.lns.inventory.exception.DuplicateSupplierException;
import com.lns.inventory.exception.ProductNotFoundException;
import com.lns.inventory.exception.SupplierNotFoundException;
import com.lns.inventory.mapper.SupplierMapper;
import com.lns.inventory.repository.SupplierRepository;
import com.lns.inventory.service.SupplierService;
import com.lns.inventory.specification.SupplierSpecification;
import lombok.RequiredArgsConstructor;
//import org.hibernate.query.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService{

    private final SupplierRepository supplierRepository;

    public SupplierResponseDTO createSupplier(SupplierRequestDTO request) {
        if (supplierRepository.existsBySupplierCode(request.getSupplierCode())) {
            throw new DuplicateSupplierException("Supplier code already exists.");
        }
        if (supplierRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateSupplierException("Email already exists.");
        }
        if (supplierRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateSupplierException("Phone number already exists.");
        }
        Supplier supplier = SupplierMapper.toEntity(request);
        Supplier savedSupplier = supplierRepository.save(supplier);
        return SupplierMapper.toResponseDTO(savedSupplier);
    }

    public SupplierResponseDTO updateSupplier(Long id, SupplierRequestDTO request) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow(() -> new SupplierNotFoundException(id));
        if (!supplier.getSupplierCode().equals(request.getSupplierCode())
                && supplierRepository.existsBySupplierCode(request.getSupplierCode())) {
            throw new DuplicateSupplierException("Supplier code already exists.");
        }
        if (!supplier.getEmail().equals(request.getEmail())
                && supplierRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateSupplierException("Email already exists.");
        }
        if (!supplier.getPhone().equals(request.getPhone())
                && supplierRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateSupplierException("Phone number already exists.");
        }
        supplier.setSupplierCode(request.getSupplierCode());
        supplier.setCompanyName(request.getCompanyName());
        supplier.setContactPerson(request.getContactPerson());
        supplier.setEmail(request.getEmail());
        supplier.setPhone(request.getPhone());
        supplier.setAddress(request.getAddress());
        supplier.setCity(request.getCity());
        supplier.setState(request.getState());
        supplier.setCountry(request.getCountry());
        supplier.setPostalCode(request.getPostalCode());
        supplier.setStatus(request.getStatus());
        Supplier updatedSupplier = supplierRepository.save(supplier);
        return SupplierMapper.toResponseDTO(updatedSupplier);
    }

    public SupplierResponseDTO getSupplierById(Long id) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow(() -> new SupplierNotFoundException(id));
        return SupplierMapper.toResponseDTO(supplier);
    }

    public List<SupplierResponseDTO> getAllSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(SupplierMapper::toResponseDTO)
                .toList();
    }

    public void deleteSupplier(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                        .orElseThrow(() -> new ProductNotFoundException(id));
        if (!supplier.getProducts().isEmpty()) {
            throw new IllegalStateException("Supplier cannot be deleted because products are associated with it.");
        }
        supplierRepository.delete(supplier);
    }

    public Page<SupplierResponseDTO> searchSuppliers(SupplierSearchRequest request){
            Sort sort = request.getDirection().equalsIgnoreCase("desc")
                    ? Sort.by(request.getSortBy()).descending()
                    : Sort.by(request.getSortBy()).ascending();
            Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
            Specification<Supplier> specification = Specification.unrestricted();
            if (request.getCompanyName() != null && !request.getCompanyName().isBlank()) {
                specification = specification.and(SupplierSpecification.hasCompanyName(request.getCompanyName()));
            }
            if (request.getCity() != null && !request.getCity().isBlank()) {
                specification = specification.and(SupplierSpecification.hasCity(request.getCity()));
            }
            if (request.getStatus() != null) {
                specification = specification.and(SupplierSpecification.hasStatus(request.getStatus()));
            }
            return supplierRepository.findAll(specification, pageable).map(SupplierMapper::toResponseDTO);
    }
}