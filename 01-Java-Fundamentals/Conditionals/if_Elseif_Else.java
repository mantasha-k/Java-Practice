package Conditionals;
import java.util.Scanner;

public class if_Elseif_Else {
    public static void main(String[] args)
    {
        int age;
        System.out.println("Enter your age: ");

        Scanner sc = new Scanner(System.in);
        age=sc.nextInt();

        if(age>56)
        {
            System.out.println("You are experienced");
        }

        else if(age>46)
        {
            System.out.println("You are semi-experienced");
        }

        else if(age>36)
        {
            System.out.println("You are semi-semi-experienced");
        }

        else
        {
            System.out.println("You are not experienced");
        }
        
        if(age==2)//diff block....not part of ladder
        {
            System.out.println("You are a baby");
        }

        sc.close();
    }
}
