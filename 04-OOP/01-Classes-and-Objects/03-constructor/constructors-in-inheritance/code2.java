class Base2{
    Base2()
    {
        System.out.println("I am a constructor");
    }
}

class Derived2 extends Base2
{
    Derived2()
    {
        System.out.println("I am a derived class constructor");
    }
}

public class code2
{
    public static void main(String[] args) {
        Base2 b = new Base2(); //this will call Base class constructor

        System.out.println();
        
        Derived2 d = new Derived2(); //this will call Base class constructor and then Derived class constructor
    }
}
