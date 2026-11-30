package models;

import base.BaseEntity;

public class Customer implements BaseEntity {
    private int id;
    private String name;
    private String email;
    private double balance;

    public Customer() {
    }

    public Customer(String name, String email, double balance) {
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "id=" + id
                + ", имя=" + name
                + ", email=" + email
                + ", баланс=" + balance + " руб";
    }
}