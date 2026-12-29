abstract class Animal
{
    abstract void sound();
}

// Separate named subclass
class Dog extends Animal
{
    @Override
    void sound()
    {
        System.out.println("Barking");
    }
}

public class withoutAnonymousClass
{
    public static void main(String[] args)
    {
        Animal a = new Dog();

        a.sound();
    }
}