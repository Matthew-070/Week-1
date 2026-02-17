import java.util.Scanner;

public class Area 
{
    public static void main (String[] args)
    {
        int area, base, height;

        Scanner input = new Scanner (System.in);

        System.out.println("Enter the base length");
        base = input.nextInt();

        System.out.println("Enter the base length");
        height = input.nextInt();

        area = height * base;
        
        System.out.println("Area: " + area);
    }
}
