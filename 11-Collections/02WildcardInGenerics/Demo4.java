//arrays are COVARIENT
public class Demo4 {
    public static void main(String[] args) {
        Dog4[] dogs=new Dog4[10];
        Animal4[] animals=dogs;//allowed but risky

        //can write like this
        animals[0]=new Dog4();
        animals[1]=new Dog4();
        animals[2]=new Dog4();
        animals[3]=new Dog4();

        //but cant write like this
        //animals[4]=new Animal4();//java.lang.ArrayStoreException
        //runtime excep

        //reading is ok
        for(Animal4 element : animals)
        {
            if(element==null) continue;

            element.eat();
        }

    }
}
class Animal4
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

class Dog4 extends Animal4
{
    void eat()
    {
        System.out.println("Dog is Eating");
    }

    void bark()
    {
        System.out.println("Barking");
    }
}