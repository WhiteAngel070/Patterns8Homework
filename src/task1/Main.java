package task1;

public class Main {
    public static void main(String[] args) {
        Beverage espresso = new Espresso();
        System.out.println(espresso.getDescription() + " $" + espresso.cost());

        Beverage espressoWithMilkSugar = new Sugar(new Milk(new Espresso()));
        System.out.println(espressoWithMilkSugar.getDescription() + " $" + espressoWithMilkSugar.cost());

        Beverage fancyLatte = new WhippedCream(new Syrup(new Latte(), "Vanilla"));
        System.out.println(fancyLatte.getDescription() + " $" + fancyLatte.cost());

        Beverage mochaDeluxe = new Sugar(new Milk(new Milk(new Mocha())));
        System.out.println(mochaDeluxe.getDescription() + " $" + mochaDeluxe.cost());
    }
}
