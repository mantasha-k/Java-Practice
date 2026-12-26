public class ObjectAsUniversalType {
    public static void main(String[] args) {

        Box b1 = new Box(10);
        System.out.println(b1.getValue());

        // The Box class can store different data types because
        // its value is declared as Object.
        Box b2 = new Box("Mantasha");
        Box b3 = new Box(7.31);
        Box b4 = new Box(false);

        // System.out.println(b1.getValue() + 5); // Compile-time error

        // getValue() returns Object, so the compiler cannot
        // guarantee that the returned value is an Integer.
        // Explicit typecasting is required before performing arithmetic.
        System.out.println((int) b1.getValue() + 5);

        // We can also store the returned values in their respective
        // wrapper class references after typecasting.
        Integer x = (Integer) b1.getValue();
        String s = (String) b2.getValue();
        Boolean b = (Boolean) b4.getValue();

        System.out.println(x + 5);
        System.out.println(s + 7); // String concatenation
        System.out.println(b);

        // String str = (String) b1.getValue();
        // Runtime error: ClassCastException
        // b1 contains an Integer, not a String.
    }
}

// Using Object as a universal type
class Box {

    private Object value;

    Box(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}

/*
 * Limitations of using Object as a Universal Type:
 *
 * 1. Type information is not preserved at compile time.
 * 2. Any type of object can be inserted, even if it is not expected.
 * 3. Explicit typecasting is required while retrieving values.
 * 4. Incorrect typecasting can cause ClassCastException at runtime.
 *
 * Generics solve these problems by providing compile-time type safety.
 */
