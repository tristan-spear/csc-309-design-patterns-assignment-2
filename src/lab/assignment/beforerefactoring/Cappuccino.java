package lab.assignment.beforerefactoring;
//import lab.assignment.beforerefactoring.CoffeeTemplate;

public class Cappuccino extends CoffeeTemplate
{
    public void addIngredients()
    {
        System.out.println("Add hot milk");
        System.out.println("Add cinnamon");
    }

    public void finalTouch()
    {
        System.out.println("Top with milk foam");
    }
}