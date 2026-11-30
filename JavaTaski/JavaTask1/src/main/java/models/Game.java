package models;

import base.BaseEntity;

import java.util.ArrayList;
import java.util.List;

public class Game implements BaseEntity {
    private int id;
    private String title;
    private String genre;
    private int releaseYear;
    private String editionType;
    private double price;
    private boolean inStock;
    private List<Integer> platformIds;

    public Game() {
        this.platformIds = new ArrayList<>();
    }

    public Game(String title, String genre, int releaseYear,
                String editionType, double price, boolean inStock) {
        this(title, genre, releaseYear, editionType, price, inStock, new ArrayList<>());
    }

    public Game(String title, String genre, int releaseYear,
                String editionType, double price, boolean inStock,
                List<Integer> platformIds) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.editionType = editionType;
        this.price = price;
        this.inStock = inStock;
        this.platformIds = platformIds == null ? new ArrayList<>() : platformIds;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getEditionType() {
        return editionType;
    }

    public void setEditionType(String editionType) {
        this.editionType = editionType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean getInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public List<Integer> getPlatformIds() {
        return platformIds;
    }

    public void setPlatformIds(List<Integer> platformIds) {
        this.platformIds = platformIds == null ? new ArrayList<>() : platformIds;
    }

    @Override
    public String toString() {
        return "id=" + id
                + ", название=\"" + title + "\""
                + ", жанр=" + genre
                + ", год=" + releaseYear
                + ", издание=" + editionType
                + ", цена=" + price + " руб"
                + ", в наличии=" + (inStock ? "да" : "нет")
                + ", платформы(id)=" + platformIds;
    }
}