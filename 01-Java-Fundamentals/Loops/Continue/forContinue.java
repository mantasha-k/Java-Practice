package Loops.Continue;

public class forContinue {
    public static void main(String[] args) {
        for(int i=0; i<5; i++)
        {
            if(i==2)
            {
                System.out.println("Skipping for 2");
                continue;
            }
            System.out.println(i);
            System.out.println("Java is great");
        }

        System.out.println("Loop ends here");
    }
}
