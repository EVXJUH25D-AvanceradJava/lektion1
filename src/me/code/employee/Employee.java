package me.code.employee;

// En basklass för alla typer av anställda (CEO, Admin, Product manager)
// Den är till för att visa hur vi kan ärva fält och metoder (inheritance) för att återanvända dem
// För inheritance kan vi tänka i is-a banor:
// CEO is-a Employee ✓
// Admin is-a Employee ✓
// CoffeeMachine is-a Employee ✕
// Main is-a Employee ✕
// Transaction is-a Employee ✕
public class Employee {

    // Alla anställda har en lön, och den delas med alla klasser
    // Eller med andra ord: alla klasser som ärver ifrån Employee får en lön på grund av
    //  att den definieras här
    public double salary;

    public boolean checkSalary() {
        return true;
    }

    public void increaseSalary() {}
    public void paySalary() {}

}
