package com.lns.inventory.service;

import com.lns.inventory.dto.request.CustomerRequestDTO;
import com.lns.inventory.dto.response.CustomerResponseDTO;
import com.lns.inventory.entity.Customer;
import com.lns.inventory.exception.CustomerNotFoundException;
import com.lns.inventory.exception.DuplicateCustomerException;
import com.lns.inventory.mapper.CustomerMapper;
import com.lns.inventory.repository.CustomerRepository;
import com.lns.inventory.specification.CustomerSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.lns.inventory.dto.request.CustomerSearchRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateCustomerException("Email already exists.");
        }
        if (customerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateCustomerException("Phone number already exists.");
        }
        Customer customer = CustomerMapper.toEntity(request);
        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.toResponseDTO(savedCustomer);
    }

    public List<CustomerResponseDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerMapper::toResponseDTO)
                .toList();
    }

    public CustomerResponseDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        return CustomerMapper.toResponseDTO(customer);
    }

    public CustomerResponseDTO updateCustomer(
            Long id,
            CustomerRequestDTO request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        if (!customer.getEmail().equals(request.getEmail())
                && customerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateCustomerException("Email already exists.");
        }

        if (!customer.getPhone().equals(request.getPhone())
                && customerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateCustomerException("Phone number already exists.");
        }
        customer.setCustomerName(request.getCustomerName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
        customer.setCity(request.getCity());
        customer.setState(request.getState());
        customer.setCountry(request.getCountry());
        customer.setPostalCode(request.getPostalCode());
        customer.setStatus(request.getStatus());
        Customer updatedCustomer = customerRepository.save(customer);
        return CustomerMapper.toResponseDTO(updatedCustomer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        customerRepository.delete(customer);
    }

    public Page<CustomerResponseDTO> searchCustomers(CustomerSearchRequest request) {
        Sort sort = request.getDirection().equalsIgnoreCase("desc")
                ? Sort.by(request.getSortBy()).descending()
                : Sort.by(request.getSortBy()).ascending();

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<Customer> specification = Specification.unrestricted();
        if (request.getCustomerName() != null && !request.getCustomerName().isBlank()) {
            specification = specification.and(
                    CustomerSpecification.hasCustomerName(request.getCustomerName()));
        }
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            specification = specification.and(
                    CustomerSpecification.hasEmail(request.getEmail()));
        }
        if (request.getCity() != null && !request.getCity().isBlank()) {
            specification = specification.and(
                    CustomerSpecification.hasCity(request.getCity()));
        }

        if (request.getStatus() != null) {
            specification = specification.and(
                    CustomerSpecification.hasStatus(request.getStatus()));
        }
        return customerRepository.findAll(specification, pageable).map(CustomerMapper::toResponseDTO);
    }
}