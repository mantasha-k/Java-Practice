import java.util.List;
import java.util.ArrayList;

public class Demo5 {
    public static void main(String[] args) {
        List<Dog> dogs=new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new Dog());
        //fun(dogs);//The method fun(List<Animal>) in the type Demo5 is not applicable for the arguments (List<Dog>)
        //compile time error
        //due to breaking of parent-child relationship in generics

        List<Animal> animals=new ArrayList<>();
        animals.add(new Animal());
        animals.add(new Animal());
        fun(animals);
    }

    static void fun(List<Animal> animals)
    {
        for(Animal element: animals)
        {
            element.eat();
        }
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
