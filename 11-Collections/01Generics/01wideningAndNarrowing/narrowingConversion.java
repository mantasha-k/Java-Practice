/*
Narrowing Conversion (Explicit)

Converting a larger data type into a smaller data type.
- Requires explicit type casting.
- There may be loss of data.
*/
public class narrowingConversion {
    public static void main(String[] args) {

        double num = 100.75;

        // Narrowing: double to int
        int n = (int) num;

        System.out.println("Double: " + num);
        System.out.println("Integer: " + n);
    }
}
