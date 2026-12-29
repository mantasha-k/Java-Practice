abstract class Animal
{
    abstract void sound();
}

public class withAnonymousClass
{
    public static void main(String[] args)
    {
        Animal a = new Animal()
        {
            @Override
            void sound()
            {
                System.out.println("Barking");
            }
        };

        a.sound();
    }
}