package UserInput;
import java.util.Scanner;

public class HasNextIntegerInput {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter number which u want to check is Integer or not: ");//7
        boolean b1=sc.hasNextInt();//b1=true

        System.out.println(b1);//true printed

        sc.close();
    }
}
