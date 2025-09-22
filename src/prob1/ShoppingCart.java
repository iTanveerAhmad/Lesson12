package prob1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantity = 0;
        boolean valid = false;

        while(!valid) {

            System.out.print("Enter quantity of items to add (1-50): ");
            try {
                quantity = sc.nextInt();

                if (quantity < 1 || quantity > 50) {
                    throw new IllegalArgumentException("Wrong value! Please try again!");
                }
                valid = true;

            }catch(InputMismatchException e){
                System.out.println("Invalid input type! Please enter an integer.");
                sc.next(); // consume the invalid input
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }

        }

        System.out.println("Successfully added " + quantity + " items to your cart!");
        sc.close();
    }

}
