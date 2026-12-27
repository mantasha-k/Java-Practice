class Parent {
    static void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    static void display() {
        System.out.println("Child");
    }
}

public class whyStaticMethodNotOverriden {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display();//Parent--> o/p
    }
}

/*
Although obj refers to a Child object, the Parent method gets called.
Because static methods are resolved using the reference type at compile time, rather than the actual object type at runtime.
This is called Method Hiding, not method overriding.

Method Overriding|	Method Hiding

Instance methods|	    Static methods
Runtime resolution|	    Compile-time resolution
Actual object type determines method|	    Reference/class type determines method
Runtime polymorphism|	    Not runtime polymorphism
*/