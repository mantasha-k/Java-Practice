class Animal{
    void sound()
    {
        System.out.println("Animal sound");
    }
}

class Cat extends Animal{
    @Override//helps the compiler catch accidental signature mismatches.
    void sound()
    {
        System.out.println("Meow");
    }
}

public class methodOverriding {
    public static void main(String[] args) {
        Animal a=new Cat();//Animal is the reference type, but the actual object is Cat
        a.sound();//method resolution depends on the actual object type, not the reference type.
    }
}

//it is run time polymorphism
//method name & parameter list must be same
//Return type must be the same or compatible (covariant return type).

/*
Method Overriding-->Child class provides its own implementation of a parent method.
Runtime Polymorphism-->Same method call can produce different behaviour depending on the actual object.
Dynamic Method Dispatch-->Java's runtime mechanism for selecting the overridden method.
*/

/*
- static methods cannot be overridden (they are hidden).//Because static methods belong to the class, not to individual objects
- private methods cannot be overridden.
- final methods cannot be overridden.
 */