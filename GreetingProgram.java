import java.util.Scanner;
import java.io.IOException;
import java.nio.file.*;

public class GreetingProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        // Ask for user input
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.close();

      
        String greeting = "Hello, " + name + "! You are " + age + " years old.";
    
        System.out.println(greeting);
      
        try {
            Path filePath = Paths.get("greeting.txt");
            Files.writeString(filePath, greeting);
            System.out.println("Your greeting has been saved to greeting.txt");
        } catch (IOException e) {
            System.out.println("An error occurred while writing the file: " + e.getMessage());
        }
    }
}