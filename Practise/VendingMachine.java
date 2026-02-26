import java.util.Scanner;

public class VendingMachine {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\t Welcome to Vending Machine\n");

        System.out.print("Enter the Machine's Stock: ");
        double Stock = sc.nextDouble();
        System.out.print("Enter the Machine's Available Exchange: ");
        double Exc = sc.nextDouble();
        System.out.print("Enter your Desired Item: ");
        String item = sc.next();
        sc.nextLine();
        System.out.print("Enter the Price of the Item: ");
        double price = sc.nextDouble();
        System.out.print("Enter Your Desired Quantity: ");
        double Qty = sc.nextDouble();

        System.out.println("------------------------------------");

        if (Qty <= 0) {
            System.out.println("Invalid Quantity");
        } else if (Qty > Stock) {
            System.out.println("Insufficient Stock");
            return;
        } else {
            double Total = Qty * price;
            System.out.println("Your total is $" + Total);

            double paid = 0.0;

            while (paid < Total) {
                double remaining = Total - paid;
                System.out.println("Your Remaining Balance is $" + remaining);
                System.out.print("Insert Amount: ");
                double comp = sc.nextDouble();
                if (comp > 0) {
                    paid += comp;
                } else {
                    System.out.println("Insert an Invalid Amount");
                }
            }

            System.out.println(" Total Amount Paid: $" + paid);
            double change = paid - Total;

            if (Exc >= change) {
                System.out.println("------------------------------------");
                System.out.println("Transaction Successful\n"
                        + "Dispensing: " + Qty + " "
                        + item + "(s)");
                System.out.println("Dispensing Change: " + change + "$");
            } else {
                System.out.println("------------------------------------");
                System.out.println("Machine Don't Have Enough Change");
                System.out.println("Refunding" + change);
            }
        }
        sc.close();
    }
}
