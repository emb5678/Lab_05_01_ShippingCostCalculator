import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("How much does your item cost?");
        double itemCost = in.nextDouble();

        if (itemCost <= 100){
            System.out.println("You do not have nay shipping costs!");
        }
        else {
            double shippingCost = 0.02 * itemCost;
            double totalItemCost = shippingCost + itemCost;

            System.out.println("Your shipping cost is $" + shippingCost);
            System.out.println("Your total cost is $" + totalItemCost);
        }
    }
}