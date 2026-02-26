import java.util.Scanner;

public class basicarea {
    public static void main(String[] args){
        //Calculate the Area of Rectangle

        float height = 0;
        float width  = 0;
        float area = 0;

        Scanner scanner = new Scanner (System.in);

        System.out.print("Enter the height: ");
        height = scanner.nextFloat();

        System.out.print("Enter the width: ");
        width = scanner.nextFloat();

        area = height * width;

        System.out.println("The Area of the Rectangle is " +area);

        scanner.close();
    }
}
