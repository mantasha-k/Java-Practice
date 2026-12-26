package UserInput;
import java.util.Scanner;

public class ByteInput {
    
    public static void main(String[] args)
    {
        System.out.println("Taking input from the user: ");

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter number 1");
        byte a=sc.nextByte();

        System.out.println("Enter number 2");
        byte b=sc.nextByte();

        //byte sum=a+b; //a+b is evaluated as int here...so phle typecast krdo int se byte me then assign kro 
        byte sum = (byte)(a + b);

        System.out.println("The sum of these numbers is");
        System.out.println(sum);

        //optional
        sc.close();
    }
}