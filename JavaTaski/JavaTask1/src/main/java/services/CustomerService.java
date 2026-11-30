package services;

import models.Customer;
import repositories.RepositoryInterface;

import java.util.List;

public class CustomerService implements ServiceInterface<Customer> {
    private final RepositoryInterface<Customer> customerRepository;

    public CustomerService(RepositoryInterface<Customer> customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void create(Customer customer) {
        customerRepository.create(customer);
    }

    @Override
    public Customer getById(int id) {
        return customerRepository.getById(id);
    }

    @Override
    public List<Customer> getAll() {
        return customerRepository.getAll();
    }

    @Override
    public void update(Customer customer) {
        customerRepository.update(customer);
    }

    @Override
    public void delete(int id) {
        customerRepository.delete(id);
    }


    public void addBalance(int customerId, double amount) {
        Customer customer = customerRepository.getById(customerId);
        if (customer != null && amount > 0) {
            customer.setBalance(customer.getBalance() + amount);
            customerRepository.update(customer);
        }
    }
}