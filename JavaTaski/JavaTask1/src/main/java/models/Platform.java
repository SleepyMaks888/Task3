package models;

import base.BaseEntity;

public class Platform implements BaseEntity {
    private int id;
    private String name;
    private String model;
    private int releaseYear;

    public Platform() {
    }

    public Platform(String name, String model, int releaseYear) {
        this.name = name;
        this.model = model;
        this.releaseYear = releaseYear;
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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    @Override
    public String toString() {
        return "id=" + id
                + ", платформа=" + name
                + ", модель=" + model
                + ", год=" + releaseYear;
    }
}