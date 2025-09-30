import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the cost of the item: ");
        double cost = input.nextDouble();
        if (cost >= 100){
            System.out.println("The shipping cost is: 0");
            System.out.println("The total cost of your item is: " + cost);
        }
        else {
            double shippingCost = cost * .02;
            double total = shippingCost + cost;
            System.out.println("The shipping cost is : " + shippingCost);
            System.out.println("The total cost of your item with shipping is : " + total);
        }
    }
}
