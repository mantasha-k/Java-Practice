public class BoundedTypeParameterWithInterface {
    public static void main(String[] args) {
        Box<Fish>b1=new Box<>();
        // Box<Dog>b2=new Box<>();//Bound mismatch
        // Box<Animal>b3=new Box<>();//Bound mismatch
    }
}

class Animal
{
    void display()
    {
        System.out.println("Displaying Animal");
    }
}

interface Swimmable{
    void swim();
}

class Dog extends Animal{

}

class Box<T extends Animal & Swimmable>{//sirf Fish ke saath kaam kr skte ho
    T value;
}

class Fish extends Animal implements Swimmable{
    @Override
    public void swim()
    {
        System.out.println("Fish is swimming");
    }
}

//<T extends Class & Interface1,Interface2>