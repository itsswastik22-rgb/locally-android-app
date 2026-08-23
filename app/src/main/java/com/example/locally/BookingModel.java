package com.example.locally;

public class BookingModel {
    String serviceName;
    String providerName;
    String userEmail;
    String address;
    String dateTime;
    String status;

    public BookingModel() {
    }


    public BookingModel(String serviceName, String providerName, String userEmail, String address, String dateTime, String status) {
        this.serviceName = serviceName;
        this.providerName = providerName;
        this.userEmail = userEmail;
        this.address = address;
        this.dateTime = dateTime;
        this.status=status;
    }

    public String getStatus() {
        return status;
    }


    public String getServiceName() {
        return serviceName;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getAddress() {
        return address;
    }

    public String getDateTime() {
        return dateTime;
    }
    String id;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
