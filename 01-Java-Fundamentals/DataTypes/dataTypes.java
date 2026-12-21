package DataTypes;

public class dataTypes {
    public static void main(String[] args) {

        //Primitive/Built-in type--> 8
        //int is the default type for integer literals.
        // 1. Integer types
        byte age = 21;
        short year = 2026;
        int population = 1000000;
        long phoneNumber = 9876543210L;//long literals use L or l at the end.

        //double is the default type for decimal literals.
        // 2. Floating-point types
        float price = 99.99f;//float requires f or F at the end.
        double pi = 3.14159265359;

        // 3. Character type
        char grade = 'A';

        // 4. Boolean type
        boolean isStudent = true;

        // 5. Non-primitive/Derived type--> arrays, strings, classes and interfaces
        String name = "Mantasha";//string is a class not a primitive datatype, but since it has a special support in java thats why it can be used similar to primitive datatype
        // or 
        // String name=new String("Mantasha"); //name is reference and "Mantasha" is object 

        System.out.println("Byte: " + age);
        System.out.println("Short: " + year);
        System.out.println("Int: " + population);
        System.out.println("Long: " + phoneNumber);
        System.out.println("Float: " + price);
        System.out.println("Double: " + pi);
        System.out.println("Char: " + grade);
        System.out.println("Boolean: " + isStudent);
        System.out.println("String: " + name);
    }
}
