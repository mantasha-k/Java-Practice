/*
Widening Conversion (Implicit)

Converting a smaller data type into a larger data type.
- Done automatically by Java.
- No explicit type casting required.
- Generally, no loss of data.

Order:
byte → short(2 byte) → int(4 byte) → long(8 byte) → float(4 byte) → double(8 byte)
[Widening is based on the type conversion rules, not simply on the number of bits or precision. So, long(8 byte) → float(4 byte) is possible]

char(2 byte) → int → long → float → double
*/

public class wideningConversion {
    public static void main(String[] args) {

        int num = 100;

        // Widening: int to double
        double d = num;

        System.out.println("Integer: " + num);
        System.out.println("Double: " + d);
    }
}
