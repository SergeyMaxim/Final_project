package ru.education.qadesk.models;

public class Ad {
    private String title;
    private final String description;
    private final String category;
    private final String price;
    private final String city;

    public Ad(String title, String description, String category, String price, String city) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.city = city;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getPrice() {
        return price;
    }

    public String getCity() {
        return city;
    }
}