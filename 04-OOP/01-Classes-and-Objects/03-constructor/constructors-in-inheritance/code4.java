class Base4{
    Base4()
    {
        System.out.println("I am a constructor");
    }

    Base4(int a)
    {
        System.out.println("I am an overloaded constructor with value of a as: "+a);
    }
}

class Derived4 extends Base4
{
    
    Derived4()
    {
        super(0);
        System.out.println("I am a derived class constructor");
    }
}

public class code4
{
    public static void main(String[] args) {
        Base4 b = new Base4(); //this will call Base class constructor

        System.out.println();
        
        Derived4 d = new Derived4(); //this will call Base class constructor-->(Taking arguments wala) and then Derived class constructor
    }
}
