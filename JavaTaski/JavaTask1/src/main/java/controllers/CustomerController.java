package controllers;

import console.InputHelper;
import models.Customer;
import services.CustomerService;
import services.PurchaseService;

import java.util.List;

public class CustomerController implements ControllerInterface {
    private final CustomerService customerService;
    private final PurchaseService purchaseService;
    private final InputHelper input;

    public CustomerController(CustomerService customerService,
                              PurchaseService purchaseService,
                              InputHelper input) {
        this.customerService = customerService;
        this.purchaseService = purchaseService;
        this.input = input;
    }

    @Override
    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("=== Покупатели ===");
            System.out.println("1. Создать");
            System.out.println("2. Посмотреть по id");
            System.out.println("3. Посмотреть все");
            System.out.println("4. Изменить");
            System.out.println("5. Удалить");
            System.out.println("6. Пополнить баланс");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");

            String choice = input.readLine();
            if (choice == null) continue;

            switch (choice) {
                case "1": create(); break;
                case "2": read(); break;
                case "3": readAll(); break;
                case "4": update(); break;
                case "5": delete(); break;
                case "6": addBalance(); break;
                case "0": return;
                default: System.out.println("Нет такого пункта меню");
            }
        }
    }

    @Override
    public void create() {
        String name = input.readRussianName("Введите имя покупателя");
        if (name == null) return;

        String email = input.readEmail("Введите email");
        if (email == null) return;

        Double balance = input.readDouble("Введите баланс", 0, 999999);
        if (balance == null) return;

        Customer customer = new Customer(name, email, balance);
        customerService.create(customer);
        System.out.println("Объект создан:");
        System.out.println(customer);
        readAll();
    }

    @Override
    public void read() {
        Integer id = input.readId("Введите id покупателя");
        if (id == null) return;
        Customer customer = customerService.getById(id);
        if (customer == null) {
            System.out.println("Покупатель не найден");
        } else {
            System.out.println(customer);
        }
    }

    @Override
    public void readAll() {
        List<Customer> customers = customerService.getAll();
        if (customers.isEmpty()) {
            System.out.println("Список покупателей пуст");
            return;
        }
        System.out.println("--- Список покупателей ---");
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    @Override
    public void update() {
        Integer id = input.readId("Введите id покупателя");
        if (id == null) return;
        Customer customer = customerService.getById(id);
        if (customer == null) {
            System.out.println("Покупатель не найден");
            return;
        }

        String name = input.readRussianName("Введите новое имя покупателя");
        if (name == null) return;

        String email = input.readEmail("Введите новый email");
        if (email == null) return;

        Double balance = input.readDouble("Введите новый баланс", 0, 999999);
        if (balance == null) return;

        customer.setName(name);
        customer.setEmail(email);
        customer.setBalance(balance);
        customerService.update(customer);
        System.out.println("Объект изменён:");
        System.out.println(customer);
        readAll();
    }

    @Override
    public void delete() {
        Integer id = input.readId("Введите id покупателя");
        if (id == null) return;
        Customer customer = customerService.getById(id);
        if (customer == null) {
            System.out.println("Покупатель не найден");
            return;
        }
        if (purchaseService.hasPurchasesByCustomer(id)) {
            System.out.println("Нельзя удалить покупателя: у него есть покупки");
            return;
        }
        customerService.delete(id);
        System.out.println("Объект удалён");
        readAll();
    }

    private void addBalance() {
        Integer id = input.readId("Введите id покупателя");
        if (id == null) return;
        Customer customer = customerService.getById(id);
        if (customer == null) {
            System.out.println("Покупатель не найден");
            return;
        }
        Double amount = input.readDouble("Введите сумму пополнения", 1, 999999);
        if (amount == null) return;
        customerService.addBalance(id, amount);
        System.out.println("Баланс пополнен. Новый баланс: "
                + customerService.getById(id).getBalance() + " руб");
        readAll();
    }
}