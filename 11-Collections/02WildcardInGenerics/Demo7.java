//List<? extends Animal7> is COVARIENT
import java.util.ArrayList;
import java.util.List;

public class Demo7 {
    public static void main(String[] args) {
        List<Dog7> dogs=new ArrayList<>();
        dogs.add(new Dog7());
        dogs.add(new Dog7());
        fun(dogs);

        List<Animal7> animals=new ArrayList<>();
        animals.add(new Animal7());
        animals.add(new Animal7());
        fun(animals);

        List<Integer>l=new ArrayList<>();
        //fun(l);//The method fun(List<? extends Animal1>) in the type Demo7 is not applicable for the arguments (List<Integer>)
        //compile time error
    
    }

    //use wildcard with upperbound(extends)
    static void fun(List<? extends Animal7> values)//Animal7 aur Animal7 ke subtypes ki list hi collect karega
    {
        
        //reading allowed
        //Animal7 a=values.get(0);//ok kyuki Cat bhejo ya Dog usko Animal7 me toh rkh hi skte
        for(Animal7 a:values)//
        {
            a.eat();
        }

        //writing not allowed
        //values.add(new Animal7())
        //compile time error
        //agar Animal hi bheja hota toh Animal ya Dog add krne pe no worries
        //but agar Dog ya Cat bheja ho aur Animal add krne ki koshish kr rhe tb glt h

        //values.add(new Dog7()); 
        //compile time error
        //agar Cat ki list bheja hota aur Dog add krne ki koshish kr rhe tb glt h
        
    }
}

class Animal7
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

class Dog7 extends Animal7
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

class Cat extends Animal7
{

}