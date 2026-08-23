package com.example.locally;

public class ProviderModel {

    String name, phone, rating, area, price;

    public ProviderModel(String name, String phone, String rating, String area, String price) {
        this.name = name;
        this.phone = phone;
        this.rating = rating;
        this.area = area;
        this.price = price;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getRating() { return rating; }
    public String getArea() { return area; }
    public String getPrice() { return price; }
}