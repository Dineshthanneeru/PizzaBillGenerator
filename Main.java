import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //User enters veg or non-veg
        Scanner sc = new Scanner(System.in);
        System.out.print("Is the pizza veg? (y/n): ");
        char ch = sc.next().charAt(0);
        boolean isVeg;
        if(ch == 'y'){
            isVeg = true;
        }
        else{
            isVeg = false;
        }
        // Pizza basePizza = new Pizza(isVeg);

        // //User chooses to add extra cheese or not
        // System.out.print("Do you want to add extra cheese 100 rupee (y/n): ");
        // char cheese = sc.next().charAt(0);
        // if(cheese =='y'){
        //     basePizza.addExtraCheese();
        // }

        // //User chooses to add extra toppings or not
        // System.out.print("Do you want to add extra toppings 150 rupee (y/n): ");
        // char toppings = sc.next().charAt(0);
        // if(toppings =='y'){
        //     basePizza.addExtraToppings();
        // }

        // //User chooses to take away the pizza or not
        // System.out.print("Do you want to take away 20 rupee (y/n): ");
        // char takeHome = sc.next().charAt(0);
        // if(takeHome =='y'){
        //     basePizza.takeAway();
        // }

        // //Finally the total bill is printed
        // basePizza.getBill();

        DeluxPizza dp = new DeluxPizza(isVeg);
        System.out.print("Do you want to take away i.e 20 rupee (y/n): ");
        char takeHome = sc.next().charAt(0);
        if(takeHome =='y'){
            dp.takeAway();
        }
        dp.getBill();
    }
}
