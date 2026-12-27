//List<?> is COVARIENT

//Animal, Dog ke methods nhi call kr pa rhe hain itna zyada generic hai ye List<?>
import java.util.ArrayList;
import java.util.List;

public class Demo6 {
    public static void main(String[] args) {
        List<Animal> animals=new ArrayList<>();
        animals.add(new Animal());
        animals.add(new Animal());
        fun(animals);

        List<Dog> dogs=new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new Dog());
        fun(dogs);
    }

    static void fun(List<?> values)
    {
        //READING ok only thru Object
        for(Object obj: values)
        {
            System.out.println(obj.getClass().getName());
        }

        //or
        Object obj=values.get(0);
        System.out.println(obj.getClass().getName());

        //Animal a=(Animal)obj;//risk-classCastException
        //agar Animal ya Dog ki hi list aayi tb toh theek hai
        //but agar List<Integer> bheja toh classCastException ajayega runtime pe
        //like below wale me
        //Integer i=(Integer)obj;


        //WRITING not ok
        //compile-time error
        //kyuki we dont know ki list kis chiz ki bheji jayegi...fun(Integer)/fun(dogs)/fun(String)
        //values.add(10);
        //values.add(new Dog());
        //values.add("Hello");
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
