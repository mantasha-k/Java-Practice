package Conditionals;
public class switchOfChar {
    public static void main()
    {
        char var = 'r';

        switch(var)
        {
            case 'r':
                System.out.println("You are going to become an adult");
                break;

            case 'c':
                System.out.println("You are going to get a job");
                break;

            case 'b':
                System.out.println("You are going to get retired");
                break;

            default:
                System.out.println("Enjoy your life");
        }

        System.out.println("Thankyou for using my code");
    }
}
