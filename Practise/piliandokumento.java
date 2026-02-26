
import java.util.Scanner;

public class piliandokumento {
    public static  void main(String[]args ){

        Scanner scanner = new Scanner (System.in);

        int age = 0;
        int choice;
        String name;
        String address;

        System.out.println("Welcome To the Registry!");
        System.out.println("");

        System.out.print("Enter your Name: ");
        name =  scanner.nextLine();

        System.out.print("Enter your Age: ");
        age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your Address (Province):  ");
        address = scanner.nextLine();

        System.out.println("What Info Would you Like to See?\n"
            + "1. Your Name\n"
            + "2. Your Age\n"
            + "3. Your Address\n"
            + "4. Exit\n");

        System.out.print("What is Your Choice?: ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.println("Your name is " + name);
        }else if (choice == 2){
            System.out.println("Your Age is " + age);
        }else if (choice == 3){
            System.out.println("Your Address is " + address);
        }else if (choice == 4){
            System.out.println("Exit...");
        }
        System.out.println("");

        scanner.close();
    }
}
