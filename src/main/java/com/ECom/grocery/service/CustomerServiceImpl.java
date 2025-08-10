package com.ECom.grocery.service;

import com.ECom.grocery.dto.CustomerDto;
import com.ECom.grocery.Entities.Customer;
import com.ECom.grocery.exception.ResourceNotFoundException;
import com.ECom.grocery.repository.CustomerRepository;
import com.ECom.grocery.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerDto create(CustomerDto dto) {
        Customer saved = customerRepository.save(MapperUtil.toCustomer(dto));
        return MapperUtil.toCustomerDto(saved);
    }

    @Override
    public CustomerDto update(Long id, CustomerDto dto) {
        Customer existing = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setAddress(dto.getAddress());
        existing.setPhone(dto.getPhone());
        Customer saved = customerRepository.save(existing);
        return MapperUtil.toCustomerDto(saved);
    }

    @Override
    public CustomerDto getById(Long id) {
        return customerRepository.findById(id)
                .map(MapperUtil::toCustomerDto)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
    }

    @Override
    public List<CustomerDto> getAll() {
        return customerRepository.findAll().stream().map(MapperUtil::toCustomerDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found with id " + id);
        }
        customerRepository.deleteById(id);
    }
}
