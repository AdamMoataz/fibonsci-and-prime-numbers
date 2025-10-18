
import java.util.Scanner;

public class App {

    public static void even_or_odd(int Choice) {
        System.out.println("Pick a number please. ");
        if (Choice % 2 == 0) {
            System.out.println("The number is even. ");
        } else {
            System.out.println("The number is odd. ");
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pick a number please. ");
        int Choice = sc.nextInt();
        even_or_odd(Choice);
        fibonaci_series(Choice);

    }

    public static void fibonaci_series(int range) {   // fibonaci series 0, 1 , 1 , 2 , 3 , 5 , 8
        int previous_number = 0;
        int current_number = 1;
        int next_number;
        System.out.println(previous_number);
        for (int i = 0; i < range; i++) {
            next_number = previous_number + current_number;
            System.out.println(current_number);
            previous_number = current_number;
            current_number = next_number;
        }
    }
}
