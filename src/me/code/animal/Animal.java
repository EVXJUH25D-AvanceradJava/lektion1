package me.code.animal;

// En basklass för alla djur-klasser (Cat, Dog, Horse)
// Den är till för att visa hur vi kan ärva metoder och sedan överskrida (override) med polymorphism
public class Animal {
    private int age;

    // Alla djur äter, men hur och vad de äter varierar
    public void eat() {}

    // Alla djur sover, men hur och när
    public void sleep() {}

    // Alla djur kan göra ljud, men själva ljudet varierar (katter säger meow medans hundar säger woof)
    public void makeSound() {}
}
