class Base6{
    Base6()
    {
        System.out.println("I am a constructor");
    }

    Base6(int x)
    {
        System.out.println("I am an overloaded constructor with value of x as: "+x);
    }
}


class Derived6 extends Base6
{
    
    Derived6()
    {
        //super(0);
        System.out.println("I am a derived class constructor");
    }

    Derived6(int x, int y)
    {
        super(x);
        System.out.println("I am an overloaded derived class constructor with value of y as: "+y);
    }
}


class ChildOfDerived extends Derived6
{
    ChildOfDerived()
    {
        System.out.println("I am a child of derived constructor");
    }

    ChildOfDerived(int x, int y, int z)
    {
        super(x, y);
        System.out.println("I am an overloaded child of derived class constructor with value of z as: "+z);

    }
}

public class code6
{
    public static void main(String[] args) {
        Base6 b = new Base6();//I am a constructor

        System.out.println();

        Derived6 d = new Derived6();//I am a constructor
                                    //I am a derived class constructor

        System.out.println();

        Derived6 d2 = new Derived6(14, 9);//I am an overloaded constructor with value of x as: 14
                                               //I am an overloaded derived class constructor with value of y as: 9

        System.out.println();

        ChildOfDerived cd = new ChildOfDerived();//I am a constructor
                                                // I am a derived class constructor
                                                // I am a child of derived constructor

        System.out.println();

        ChildOfDerived cd2 = new ChildOfDerived(12, 13, 15);//agar Base6(int x) ko comment out kr denge toh code nhi chalega...error ayega
        //I am an overloaded constructor with value of x as: 12
        // I am an overloaded derived class constructor with value of y as: 13
        // I am an overloaded child of derived class constructor with value of z as: 15
    }
}