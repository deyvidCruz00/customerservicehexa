package edu.uptc.swii.customerservicehexa.domain.usecases;

import java.util.List;
import java.util.Optional;

import edu.uptc.swii.customerservicehexa.domain.model.Customer;
import edu.uptc.swii.customerservicehexa.domain.ports.in.FindCustomerUseCase;
import edu.uptc.swii.customerservicehexa.domain.ports.out.CustomerRepositoryPort;

public class FindCustomersUseCaseImpl implements FindCustomerUseCase {

    private final CustomerRepositoryPort customerRepositoryPort;

    public FindCustomersUseCaseImpl(CustomerRepositoryPort customerRepositoryPort) {
        this.customerRepositoryPort = customerRepositoryPort;
    }

    @Override
    public List<Customer> findAllCustomers() {
        return customerRepositoryPort.findAll();
    }

    @Override
    public Optional<Customer> getCustomerById(Integer id) {
        return customerRepositoryPort.findById(id);
    }
}
