package me.code;

import me.code.animal.Cat;
import me.code.animal.Dog;
import me.code.employee.ProductManager;

public class Main {

    public static void main(String[] args) {
        CoffeMachine machine = new CoffeMachine();

        machine.makeCoffee();

        ProductManager productManager = new ProductManager();
        // is-a

        Dog dog = new Dog();
        dog.makeSound();

        Cat cat = new Cat();
        cat.makeSound();
    }
}
