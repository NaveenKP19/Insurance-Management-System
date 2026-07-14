package Assessment.Insurance.Project.mapper;

import Assessment.Insurance.Project.dto.CustomerDto;
import Assessment.Insurance.Project.entity.Customer;

public class CustomerMapper {

    public static CustomerDto toDto(Customer customer) {

        if (customer == null) {
            return null;
        }

        CustomerDto customerDto = new CustomerDto();

        customerDto.setId(customer.getId());
        customerDto.setFirstName(customer.getFirstName());
        customerDto.setLastName(customer.getLastName());
        customerDto.setEmail(customer.getEmail());
        customerDto.setPhoneNumber(customer.getPhoneNumber());
        customerDto.setDob(customer.getDob());
        customerDto.setAccountStatus(customer.isAccountStatus());

        return customerDto;
    }

    public static Customer toEntity(CustomerDto customerDto) {

        if (customerDto == null) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId(customerDto.getId());
        customer.setFirstName(customerDto.getFirstName());
        customer.setLastName(customerDto.getLastName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhoneNumber(customerDto.getPhoneNumber());
        customer.setDob(customerDto.getDob());
        customer.setAccountStatus(customerDto.isAccountStatus());

        return customer;
    }
}