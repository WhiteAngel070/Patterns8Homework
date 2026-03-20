package task1;

public class Syrup extends BeverageDecorator {
    private String flavor;

    public Syrup(Beverage beverage, String flavor) {
        super(beverage);
        this.flavor = flavor;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", " + flavor + " Syrup";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.6;
    }
}