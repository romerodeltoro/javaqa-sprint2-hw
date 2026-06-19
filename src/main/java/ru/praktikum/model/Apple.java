package ru.praktikum.model;

import ru.praktikum.model.constants.Colour;
import ru.praktikum.model.constants.Discount;

public class Apple extends Food {

    private String color;

    public Apple(int amount, double price, String color) {
        super(amount, price, true);
        this.color = color;
    }

    public String getColor() { return color;}

    @Override
    public double getDiscount() {
        if (Colour.RED.equals(color)) {
            return Discount.RED_APPLE_DISCOUNT;
        }
        return Discount.NO_DISCOUNT;
    }
}