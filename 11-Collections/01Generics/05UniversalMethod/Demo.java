
public class Demo {
    public static void main(String[] args) {

        // Calling getResult() with an Integer argument.
        // Explicit typecasting is required because getResult() returns Object.
        Integer y = (Integer) getResult(7);
        System.out.println(y);

        // Integer y = getResult(7);//Type mismatch: cannot convert from Object to Integer-->Compile time error
        // System.out.println(y);

        // Calling getResult() with a String argument.
        String z = (String) getResult("Hello");
        System.out.println(z);

        // Integer m = (Integer) getResult("Hello");
        // Runtime exception: ClassCastException.
        // getResult("Hello") returns a String object, which cannot be
        // cast into an Integer object.
    }

    // A method using Object as its parameter and return type.
    // It can accept and return objects of different types,
    // but explicit typecasting is required while retrieving the result.
    public static Object getResult(Object x) {
        return x;
    }
}

/*
 * Limitation:
 * Using Object loses type information at compile time.
 * Incorrect typecasting can cause ClassCastException at runtime.
 *
 * A Generic Method solves this problem by preserving type information
 * without requiring explicit typecasting.
 */
