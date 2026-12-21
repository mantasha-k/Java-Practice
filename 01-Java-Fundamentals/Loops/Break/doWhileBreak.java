package Loops.Break;

public class doWhileBreak {
    public static void main(String[] args) {
       
        int i=0;
        do
        {
            System.out.println(i);
            System.out.println("Joy");

            if(i==2)
            {
                System.out.println("Ending the loop");
                break;
            }
            i++;
        }while(i<5);

        System.out.println("Loop ends here");
    }
}
