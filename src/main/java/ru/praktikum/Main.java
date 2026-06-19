package ru.praktikum;

import ru.praktikum.model.Apple;
import ru.praktikum.model.Food;
import ru.praktikum.model.Meat;
import ru.praktikum.model.constants.Colour;

public class Main {
    public static void main( String[] args ) {

        Meat meat = new Meat(5, 100.0);
        Apple redApple = new Apple(10, 50.0, Colour.RED);
        Apple greenApple = new Apple(8, 60.0, Colour.GREEN);

        Food[] products = {meat, redApple, greenApple};
        ru.practicum.service.ShoppingCart cart = new ru.practicum.service.ShoppingCart(products);

        System.out.println("Общая сумма без скидки: " + cart.calculateTotalPrice() + " руб.");
        System.out.println("Общая сумма со скидкой: " + cart.calculateTotalPriceWithDiscount() + " руб.");
        System.out.println("Сумма вегетарианских продуктов без скидки: " + cart.calculateTotalVegetarianPrice() + " руб.");

    }
}
