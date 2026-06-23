package ru.praktikum;

import ru.praktikum.model.Apple;
import ru.praktikum.model.Food;
import ru.praktikum.model.Meat;
import ru.praktikum.model.constants.Colour;
import ru.praktikum.service.ShoppingCart;

public class Main {
    public static void main( String[] args ) {

        Meat meat = new Meat(5, 100.0);
        Apple redApple = new Apple(10, 50.0, Colour.RED);
        Apple greenApple = new Apple(8, 60.0, Colour.GREEN);

        Food[] products = {meat, redApple, greenApple};
        ShoppingCart cart = new ShoppingCart(products);

        System.out.println(String.format("Общая сумма без скидки: %s  руб.", cart.calculateTotalPrice()));
        System.out.println(String.format("Общая сумма со скидкой: %s руб.", cart.calculateTotalPriceWithDiscount()));
        System.out.println(String.format("Сумма вегетарианских продуктов без скидки: %s руб", cart.calculateTotalVegetarianPrice()));

    }
}
