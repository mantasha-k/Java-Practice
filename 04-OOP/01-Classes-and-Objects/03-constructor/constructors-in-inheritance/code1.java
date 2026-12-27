class Base1{
    Base1()
    {
        System.out.println("I am a constructor");
    }
}

class Derived1 extends Base1
{

}

public class code1
{
    public static void main(String[] args) {
        Base1 b = new Base1(); //this will call Base class constructor

        System.out.println();
        
        Derived1 d = new Derived1(); //this will also call Base class constructor
    }
}
