package ru.praktikum.service;

import ru.praktikum.model.Food;


public class ShoppingCart {

    private Food[] goods;

    public ShoppingCart(Food[] goods) {
        this.goods = goods;
    }

    public Food[] getGoods() {
        return goods;
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (Food item : goods) {
            total += item.getItemPrice();
        }
        return total;
    }

    public double calculateTotalPriceWithDiscount() {
        double total = 0;
        for (Food item : goods) {
            total += item.getItemPriceWithDiscount();
        }
        return total;
    }

    public double calculateTotalVegetarianPrice() {
        double total = 0;
        for (Food item : goods) {
            if (item.getIsVegetarian()) {
                total += item.getItemPrice();
            }
        }
        return total;
    }

}