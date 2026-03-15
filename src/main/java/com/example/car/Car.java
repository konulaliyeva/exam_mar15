package com.example.car;

public class Car {
    private String brand;
    private Engine engine;
    public Car(Engine engine) {
        this.engine = engine;
    }
    public void start() {
        System.out.println("Car is started");
    }
    public void SetEngine(Engine engine) {
        this.engine = engine;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
}
