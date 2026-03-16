package lab.assignment.beforerefactoring;

public abstract class CoffeeTemplate 
{
    
    private void boilWater() 
    {
        System.out.println("Boiling water");
    }

    private void brewEspresso() 
    {
        System.out.println("Brewing espresso");
    }

    abstract void addIngredients();

    abstract void finalTouch();

    public void prepareCoffee() 
    {
        boilWater();
        brewEspresso();
        addIngredients();
        finalTouch();
    }
}
