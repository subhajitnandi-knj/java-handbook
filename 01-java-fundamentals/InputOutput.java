// import java.io.BufferedReader;
import java.io.IOException;
// import java.io.InputStreamReader;
import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args) throws IOException {

        // BufferedReader example
        // BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        // System.out.print("Enter your name: ");
        // String name = reader.readLine();
        // System.out.println("Hello, " + name + "!");

        // System.out.print("Enter your age: ");
        // int age = Integer.parseInt(reader.readLine()); // Manual-Parsing of input to integer
        // System.out.println("You are " + age + " years old.");

        // // Close the BufferedReader
        // reader.close();

        // Scanner example
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("You are " + age + " years old.");

        sc.nextLine(); // Consume the leftover newline character after nextInt()'
        System.out.print("Enter your city: ");
        String city = sc.nextLine();
        System.out.println("You live in " + city + ".");

        // Close the Scanner
        sc.close();



    }

}
