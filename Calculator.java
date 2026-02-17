import java.util.Scanner;

public class Calculator
{
        public static void main(String[] args)
        {
            int num1;
            int num2;

            Scanner input = new Scanner(System.in);

            System.out.println("enter num 1");
            num1 = input.nextInt();

            System.out.println("enter num 1");
            num2 = input.nextInt();
            

            System.out.println("Addition: " + (num1 + num2));
            System.out.println("Subtraction: " + (num1 - num2));
            System.out.println("Multiplication: " + (num1 * num2));
            System.out.println("Division: " + (num1 / num2));
        }
}