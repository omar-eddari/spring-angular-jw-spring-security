package ma.enset.springangularjwspringsecurity.service;

import ma.enset.springangularjwspringsecurity.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {
    CustomerDTO createCustomer(CustomerDTO customerDTO);

    CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO);

    void deleteCustomer(Long id);

    CustomerDTO getCustomer(Long id);

    List<CustomerDTO> listCustomers();
}
