package lab.assignment.beforerefactoring;
//import lab.assignment.beforerefactoring.CoffeeTemplate;

public class Americano extends CoffeeTemplate
{
    public void addIngredients()
    {
        System.out.println("Add more hot water");
    }

    public void finalTouch()
    {
        System.out.println("Add sugar and cream");
    }
}