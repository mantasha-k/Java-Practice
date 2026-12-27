class Base5{
    Base5()
    {
        System.out.println("I am a constructor");
    }

    Base5(int x)
    {
        System.out.println("I am an overloaded constructor with value of x as: "+x);
    }
}

class Derived5 extends Base5
{
    
    Derived5()
    {
        //super(0);
        System.out.println("I am a derived class constructor");
    }

    Derived5(int x, int y)
    {
        super(x);
        System.out.println("I am an overloaded derived class constructor with value of y as: "+y);
    }
}

public class code5
{
    public static void main(String[] args) {
        Base5 b = new Base5(); //this will call Base class constructor

        System.out.println();
        
        Derived5 d = new Derived5(); //this will call Base class constructor-->(having no args) and then Derived class constructor

        System.out.println();

        Derived5 d2 = new Derived5(14, 9); //this will call Base class constructor-->(having arg) and then derived class constructor-->(having args)
    }
}
