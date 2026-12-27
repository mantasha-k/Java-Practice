//generics are INVARIANT
//parent-child relationship is not preserved in generics
import java.util.List;
import java.util.ArrayList;

public class Demo2 {
    public static void main(String[] args) {
        List <Dog> dogs=new ArrayList<>();
        //List <Animal> animals=dogs;
        //not allowed
        //Type mismatch: cannot convert from List<Dog> to List<Animal>
        //compile time error
    }
}
class Animal
{
    void eat()
    {
        System.out.println("Eating");
    }

    void walk()
    {
        System.out.println("Walking");
    }
}

class Dog extends Animal
{
    void bark()
    {
        System.out.println("Barking");
    }
}