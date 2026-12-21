package Loops.Continue;

public class doWhileContinue {
    public static void main(String[] args) {
       
        int i=0;
        do
        {
            i++;

            if(i==2)
            {
                System.out.println("Skipping for 2");
                continue;
            }

            System.out.println(i);
            System.out.println("Java is great");

            //i++;
        }while(i<5);

        System.out.println("Loop ends here");
    }
}
