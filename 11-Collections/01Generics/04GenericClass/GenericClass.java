public class GenericClass {
    public static void main(String[] args) {

        // Creating a Box object that stores Integer values.
        // Integer is the type argument.
        // The diamond operator <> allows Java to infer the type.
        //Box<Integer> b1 = new Box<>(10);
        //or
        Box<Integer> b1 = new Box<Integer>(10);
        System.out.println(b1.getValue() + 5);

        // Creating a Box object that stores String values.
        Box<String> b2 = new Box<>("Hello");
        System.out.println(b2.getValue() + 5); // String concatenation

        // Creating a Box object that stores Boolean values.
        Box<Boolean> b3 = new Box<>(true);
        System.out.println(b3.getValue());

        // String s = (String) b1.getValue();
        // Compile-time error: Incompatible types.
        // b1 is a Box<Integer>, so getValue() returns Integer, not String.
        // Generics provide type safety and prevent incompatible assignments.

        // System.out.println(b1.getValue().substring());
        // Compile-time error: substring() is not available in Integer.
        // Java knows that b1.getValue() returns an Integer.
    }
}

// Generic class
class Box<T> {  // T is the type parameter

    private T value;

    Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

/*
 * Advantages of Generics:
 *
 * 1. Type information is preserved at compile time.
 * 2. Provides compile-time type safety.
 * 3. No explicit typecasting is required while retrieving values.
 * 4. Prevents incompatible types from being inserted or retrieved.
 */
