package com.example;
// [B]04.02

import java.util.*;

abstract class Appliance {
    protected String name;
    protected double power;
    protected double size;
    protected double basePrice;

    public Appliance(String name, double power, double size, double basePrice) {
        this.name = name;
        this.power = power;
        this.size = size;
        this.basePrice = basePrice;
    }

    public double getPower() {
        return power;
    }

    public double getSize() {
        return size;
    }

    public abstract double getPrice();
}

class Fridge extends Appliance {
    public Fridge(String name, double power, double size) {
        super(name, power, size, 300);
    }

    @Override
    public double getPrice() {
        return basePrice + size * 50;
    }
}

class TV extends Appliance {
    public TV(String name, double power, double size) {
        super(name, power, size, 200);
    }

    @Override
    public double getPrice() {
        return basePrice + size * 40;
    }
}

class WashingMachine extends Appliance {
    public WashingMachine(String name, double power, double size) {
        super(name, power, size, 400);
    }

    @Override
    public double getPrice() {
        return basePrice + size * 60;
    }
}

class Apartment {
    public static double totalPower(Appliance[] a) {
        double sum = 0;
        for (Appliance x : a) sum += x.getPower();
        return sum;
    }

    public static void sortBySize(Appliance[] a) {
        Arrays.sort(a, Comparator.comparingDouble(Appliance::getSize));
    }

    public static Appliance[] byPriceRange(Appliance[] a, double min, double max) {
        return Arrays.stream(a)
                .filter(x -> x.getPrice() >= min && x.getPrice() <= max)
                .toArray(Appliance[]::new);
    }
}
