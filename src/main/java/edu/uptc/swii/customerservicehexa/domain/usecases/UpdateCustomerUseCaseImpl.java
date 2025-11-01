package edu.uptc.swii.customerservicehexa.domain.usecases;

import java.util.Optional;

import edu.uptc.swii.customerservicehexa.domain.model.Customer;
import edu.uptc.swii.customerservicehexa.domain.ports.in.UpdateCustomerUseCase;
import edu.uptc.swii.customerservicehexa.domain.ports.out.CustomerRepositoryPort;

public class UpdateCustomerUseCaseImpl implements UpdateCustomerUseCase {
    private final CustomerRepositoryPort customerRepositoryPort;

    public UpdateCustomerUseCaseImpl(CustomerRepositoryPort customerRepositoryPort) {
        this.customerRepositoryPort = customerRepositoryPort;
    }

    @Override
    public Optional<Customer> updateCustomer(Integer id, Customer updateCustomer) {
        // Ensure the domain model has the correct id before updating
        if (updateCustomer == null) {
            return Optional.empty();
        }
        updateCustomer.setId(id);
        return customerRepositoryPort.update(updateCustomer);
    }
}
