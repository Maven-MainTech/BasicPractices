import java.util.Scanner;
public class Activity {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int Input = 0;
        int choice;
        int display;

        System.out.print("Enter your input: ");
        Input = sc.nextInt();

        System.out.println("Select option: \n"
                + "[1] Display Even / Odd\n"
                + "[2] Display Negative / Positive\n");

        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        if(choice == 1){
            display = Input%2;
            if(display == 0){
                System.out.println("The input " + Input + " is Even");
            } else{
                System.out.println("The input " + Input + " is Odd");
            }
        }else if(choice == 2){
            if(Input > 0){
                System.out.println("The input " + Input + " is Positive");
            } else if(Input < 0) {
                System.out.println("The input " + Input + " is Negative");
            } else if (Input == 0) {
                System.out.println("The input is Zero");
            }
        }else if(choice > 1 || choice < 2){
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
