package me.code;

public class CoffeMachine {

    private String name;

    // Alla metoder görs private så att användaren/utvecklaren inte skall
    // behöva eller kunna anropa dem själv, för då måste man veta exakt hur man
    // brygger kaffe. Detta är en form av encapsulation som hjälper till med abstraction.
    private void collectBeans() {}
    private void replaceFilter() {}
    private void fillWater() {}
    private void fillBeans() {}
    private void startBrewing() {}

    // Här abstraheras "hur man gör kaffe" så att vem som helst
    // kan göra det.
    // Det är enklare att trycka på en knapp för att brygga kaffe
    // än att hålla koll på alla individuella steg (som står ovanför)
    // Alla steg måste fortfarande tas, men poängen är att användaren/utvecklaren
    // inte behöver förstå dem
    public void makeCoffee() {
        replaceFilter();
        collectBeans();
        fillBeans();
        fillWater();
        startBrewing();
    }
}
