package edu.uptc.swii.customerservicehexa.application.services;

import java.util.List;
import java.util.Optional;

import edu.uptc.swii.customerservicehexa.domain.model.Customer;
import edu.uptc.swii.customerservicehexa.domain.ports.in.CreateCustomerUseCase;
import edu.uptc.swii.customerservicehexa.domain.ports.in.DeleteCustomerUseCase;
import edu.uptc.swii.customerservicehexa.domain.ports.in.FindCustomerUseCase;
import edu.uptc.swii.customerservicehexa.domain.ports.in.UpdateCustomerUseCase;

public class CustomerService implements CreateCustomerUseCase, DeleteCustomerUseCase, FindCustomerUseCase, UpdateCustomerUseCase{

    private final CreateCustomerUseCase createCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;
    private final FindCustomerUseCase findCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;

    public CustomerService(CreateCustomerUseCase createCustomerUseCase,
            DeleteCustomerUseCase deleteCustomerUseCase, FindCustomerUseCase findCustomerUseCase,
            UpdateCustomerUseCase updateCustomerUseCase) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.deleteCustomerUseCase = deleteCustomerUseCase;
        this.findCustomerUseCase = findCustomerUseCase;
        this.updateCustomerUseCase = updateCustomerUseCase;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return createCustomerUseCase.createCustomer(customer);
    }

    @Override
    public boolean deleteCustomer(Integer id) {
        return deleteCustomerUseCase.deleteCustomer(id);
    }

    @Override
    public List<Customer> findAllCustomers() {
        return findCustomerUseCase.findAllCustomers();
    }

    @Override
    public Optional<Customer> getCustomerById(Integer id) {
        return findCustomerUseCase.getCustomerById(id);
    }

    @Override
    public Optional<Customer> updateCustomer(Integer id, Customer customer) {
        return updateCustomerUseCase.updateCustomer(id, customer);
    }
    
    
}
