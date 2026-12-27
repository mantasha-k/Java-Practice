//arrays are COVARIENT
public class Demo3 {
    public static void main(String[] args) {
        Dog[] dogs=new Dog[10];
        Animal[] animals=dogs;//allowed but risky

        //can write like this
        animals[0]=new Dog();
        animals[1]=new Dog();
        animals[2]=new Dog();
        animals[3]=new Dog();

        //but cant write like this
        //animals[4]=new Animal();//java.lang.ArrayStoreException
        //runtime excep

        //reading is ok
        for(Animal element : animals)
        {
            if(element==null) continue;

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