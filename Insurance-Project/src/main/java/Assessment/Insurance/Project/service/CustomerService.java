package Assessment.Insurance.Project.service;

import java.util.List;

import Assessment.Insurance.Project.dto.CustomerDto;

public interface CustomerService {

    CustomerDto addCustomer(CustomerDto customerDto);

    CustomerDto getCustomerById(Long id);

    List<CustomerDto> getAllCustomers();

    CustomerDto updateCustomer(Long id, CustomerDto customerDto);

    void deleteCustomer(Long id);

}