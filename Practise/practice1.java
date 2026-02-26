import java.util.Scanner;

public class practice1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner (System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Are you a working? (true/false):   ");
        boolean isWorking = scanner.nextBoolean();

        if(isWorking){
            System.out.println("Positively Working!");
        }else{
            System.out.println("Negatively Working...");
        }
        System.out.println("");

        System.out.println("Hello " +name+ "! You are now " +age+ " Years old.");
        System.out.println("Working: " +isWorking);

        scanner.close();
    }
}
