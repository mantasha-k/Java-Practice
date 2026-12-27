//Parent-Child relationship is preserved in normal objects
public class Demo1 {
    public static void main(String[] args) {
        Animal animal=new Dog();
        animal.eat();
        animal.walk();
        //animal.bark();//The method bark() is undefined for the type Animal-->compilation error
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