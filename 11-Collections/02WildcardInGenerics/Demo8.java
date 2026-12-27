//List<? super Animal8> is COUNTERVARIENT
import java.util.ArrayList;
import java.util.List;

public class Demo8 {
    public static void main(String[] args) {
        List<Animal8> animals=new ArrayList<>();
        animals.add(new Animal8());
        animals.add(new Animal8());
        fun(animals);
    }

    //Generics with lower bound(super)
    public static void fun(List<? super Animal8> values)
    {
        //Reading is only allowed thru Object
        //for(Animal8 a: values)
        //{
        //}
        //agar kisine fun(objects) bheja toh, parent(Object) ko child class(Animal) se nhi point karwa skte hain

        for(Object obj: values)
        {
            Animal8 a=(Animal8)obj;
            a.eat();
        }

        //writing is allowed
        values.add(new Animal8());//min Animal toh hai hi
        values.add(new Dog8());
        values.add(new Labrador8());
        values.add(new Cat8());
    }
}

class Animal8
{
    void eat()
    {
        System.out.println("Animal Eating");
    }

    void walk()
    {
        System.out.println("Walking");
    }
}

class Dog8 extends Animal8
{ 
    @Override
    void eat()
    {
        System.out.println("Dog Eating");
    }
    void bark()
    {
        System.out.println("Barking");
    }
}

class Labrador8 extends Dog8{

}

class Cat8 extends Animal8
{

}
