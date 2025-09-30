import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter Your Age: ");
        int age = input.nextInt();
        if (age >= 21){
            System.out.println("You get a wristband!");
        }
    }
}
