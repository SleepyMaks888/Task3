package repositories;

import models.Purchase;

import java.util.ArrayList;
import java.util.List;

public class PurchaseRepository implements RepositoryInterface<Purchase> {
    private final List<Purchase> purchases = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void create(Purchase purchase) {
        purchase.setId(nextId);
        nextId++;
        purchases.add(purchase);
    }

    @Override
    public Purchase getById(int id) {
        for (Purchase purchase : purchases) {
            if (purchase.getId() == id) {
                return purchase;
            }
        }
        return null;
    }

    @Override
    public List<Purchase> getAll() {
        return purchases;
    }

    @Override
    public void update(Purchase purchase) {
        for (int i = 0; i < purchases.size(); i++) {
            if (purchases.get(i).getId() == purchase.getId()) {
                purchases.set(i, purchase);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < purchases.size(); i++) {
            if (purchases.get(i).getId() == id) {
                purchases.remove(i);
                return;
            }
        }
    }
}