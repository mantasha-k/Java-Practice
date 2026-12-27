public class covarientReturnType
{
    public static void main(String[] args) {
        
    }
}

class Animal {
    Animal getAnimal() {
        return new Animal();
    }
}

class Dog extends Animal {

    @Override
    Dog getAnimal() {
        return new Dog();
    }
}

/*
Normally, when overriding a method, the child method must have the same return type as the parent method.

However, Java allows the child method to return a more specific subtype of the parent's return type.
*/


/*
correct-kyuki Integer is subclass of Number
class Parent {
    Number getValue() {
        return 10;
    }
}

class Child extends Parent {
    @Override
    Integer getValue() {
        return 20;
    }
}
*/


/*
incorrect-kyuki Integer aur Double Siblings hain
class Parent {
    Integer getValue() {
        return 10;
    }
}

class Child extends Parent {
    @Override
    Double getValue() {
        return 20.0;
    }
}
*/