import java.util.Scanner;
public class Shesh {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double Volts = 0.0;
        double Current = 0.0;
        double Resistance = 0.0;
        int choice = 0;

        System.out.println("What would you want to compute?\n"
            + "[1]Volts\n"
            + "[2]Current\n"
            + "[3]Resistance\n"
            + "[4}Exit\n");

        System.out.print("Enter Your Choice: ");
        choice = sc.nextInt();

        if(choice == 1){
            System.out.print("Input Current: ");
            Current = sc.nextDouble();

            System.out.print("Input Resistance: ");
            Resistance = sc.nextDouble();

            Volts = Current * Resistance;

            System.out.println("You are now " + Volts + " Volts");

        }else if (choice == 2){

            System.out.print("Input Volts: ");
            Volts = sc.nextDouble();

            System.out.print("Input Resistance: ");
            Resistance = sc.nextDouble();

            Current = Volts / Resistance;

            System.out.println("You have " + Current + " Electric Currents");
        }else if (choice == 3){

            System.out.print("Input Volts: ");
            Volts = sc.nextDouble();

            System.out.print("Input Current: ");
            Current = sc.nextDouble();

            Resistance = Volts / Current;

            System.out.println(" You have a " + Resistance + " Electric Resistance");
        }else if (choice == 4){
            System.out.println("Exiting...");
        }
        sc.close();
    }
}
