class Base3{
    Base3()
    {
        System.out.println("I am a constructor");
    }

    Base3(int a)
    {
        System.out.println("I am an overloaded constructor with value of a as: "+a);
    }
}

class Derived3 extends Base3
{
    Derived3()
    {
        System.out.println("I am a derived class constructor");
    }
}

public class code3
{
    public static void main(String[] args) {
        Base3 b = new Base3(); //this will call Base class constructor

        System.out.println();

        Derived3 d = new Derived3(); //this will call Base class constructor --->normal(without any arguments wala) and then Derived class constructor
    }
}
