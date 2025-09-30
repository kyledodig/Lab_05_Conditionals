import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("What is your Party Affiliation? (D, R, I, or O): ");
        String party = input.nextLine();
        if (party.equalsIgnoreCase("D")){
            System.out.println("You get the Democratic Donkey.");
        }
        else if (party.equalsIgnoreCase("R")){
            System.out.println("You get the Republican Elephant.");
        }
        else if (party.equalsIgnoreCase("I")){
            System.out.println("You get the Independent Person.");
        }
        else if (party.equalsIgnoreCase("O")){
            System.out.println("You get the Other Party.");
        }
        else {
            System.out.println("You did not pick a real option.");
        }
    }
}
