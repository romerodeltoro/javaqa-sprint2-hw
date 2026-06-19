package ru.praktikum.model;

import ru.praktikum.model.constants.Discount;

public class Meat extends Food {

    public Meat(int amount, double price) {
        super(amount, price, false);
    }

    @Override
    public double getDiscount() {
        return Discount.NO_DISCOUNT;
    }
}