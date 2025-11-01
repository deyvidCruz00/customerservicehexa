package edu.uptc.swii.customerservicehexa.infrastructure.config;

import edu.uptc.swii.customerservicehexa.infrastructure.repositories.JpaCustomerRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import edu.uptc.swii.customerservicehexa.application.services.CustomerService;
import edu.uptc.swii.customerservicehexa.domain.ports.out.CustomerRepositoryPort;
import edu.uptc.swii.customerservicehexa.domain.usecases.CreateCustomerUseCaseImpl;
import edu.uptc.swii.customerservicehexa.domain.usecases.DeleteCustomerUseCaseImpl;
import edu.uptc.swii.customerservicehexa.domain.usecases.FindCustomersUseCaseImpl;
import edu.uptc.swii.customerservicehexa.domain.usecases.UpdateCustomerUseCaseImpl;

@Configuration
public class ApplicationConfig {

    private final JpaCustomerRepositoryAdapter jpaCustomerRepositoryAdapter;

    ApplicationConfig(JpaCustomerRepositoryAdapter jpaCustomerRepositoryAdapter) {
        this.jpaCustomerRepositoryAdapter = jpaCustomerRepositoryAdapter;
    }

    @Bean
    public CustomerService customerService(CustomerRepositoryPort customerRepositoryPort) {
        return new CustomerService(
            new CreateCustomerUseCaseImpl(customerRepositoryPort),
            new DeleteCustomerUseCaseImpl(customerRepositoryPort),
            new FindCustomersUseCaseImpl(customerRepositoryPort),
            new UpdateCustomerUseCaseImpl(customerRepositoryPort));
    }

    @Bean
    public CustomerRepositoryPort customerRepositoryPort() {
        return jpaCustomerRepositoryAdapter;
    }

}
