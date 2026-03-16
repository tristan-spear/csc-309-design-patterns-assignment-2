package lab.assignment.beforerefactoring.clientcode;

import lab.assignment.beforerefactoring.*;

public class CoffeeClient {


    public static void main(String[] args) {
        CoffeeTemplate mocha = new Mocha();
        CoffeeTemplate cappuccino = new Cappuccino();
        CoffeeTemplate americano = new Americano();

        System.out.println("********************");
        mocha.prepareCoffee();
        System.out.println("********************");
        cappuccino.prepareCoffee();
        System.out.println("********************");
        americano.prepareCoffee();
        System.out.println("********************");

    }

}
