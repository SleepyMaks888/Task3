package repositories;

import models.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepository implements RepositoryInterface<Customer> {
    private final List<Customer> customers = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void create(Customer customer) {
        customer.setId(nextId);
        nextId++;
        customers.add(customer);
    }

    @Override
    public Customer getById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    @Override
    public List<Customer> getAll() {
        return customers;
    }

    @Override
    public void update(Customer customer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == customer.getId()) {
                customers.set(i, customer);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == id) {
                customers.remove(i);
                return;
            }
        }
    }
}