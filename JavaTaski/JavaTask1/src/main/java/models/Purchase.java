package models;

import base.BaseEntity;

public class Purchase implements BaseEntity {
    private int id;
    private int customerId;
    private int gameId;
    private int platformId;
    private String purchaseDate;
    private double amount;

    public Purchase() {
    }

    public Purchase(int customerId, int gameId, int platformId,
                    String purchaseDate, double amount) {
        this.customerId = customerId;
        this.gameId = gameId;
        this.platformId = platformId;
        this.purchaseDate = purchaseDate;
        this.amount = amount;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public int getPlatformId() {
        return platformId;
    }

    public void setPlatformId(int platformId) {
        this.platformId = platformId;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "id=" + id
                + ", customerId=" + customerId
                + ", gameId=" + gameId
                + ", platformId=" + platformId
                + ", дата=" + purchaseDate
                + ", сумма=" + amount + " руб";
    }
}