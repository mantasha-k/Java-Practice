package Operators;

public class allOperators {

    public static void main()
    {
    //1. Arithmetic Operators
    //Unary
    //1) +/-
    int x=13;
    int y=-x;//negetive operator

    System.out.println("The value of y is: "+y);

    //2) Prefix increment, Postfix Increment
    System.out.println(x++);//1st print(13) then increment(14)
    System.out.println(++x);//1st increment(15) then print(15)


    //Binary
    int a,b,c,d,e,f,g;
    a=36;
    b=7;

    c=a+b;
    d=a-b;
    e=a*b;
    f=a/b;//integer division hua kyuki d ko int declare kiya tha
    g=a%b;
    
    System.out.println(c);
    System.out.println(d);
    System.out.println(e);
    System.out.println(f);
    System.out.println(g);

    //Ternary
    int a1,b1,c1;
    a1=16;
    b1=25;
    c1=(a1>b1)?a1-b1:a1+b1;
    System.out.println(c1);

    //2. Assignment Operators
    //Simple assign
    int a2=15;
    int b2=a2-6;
    System.out.println(b2);

    //Coumpound assign/ Shorthand operator
    //a2=a2+6
    //or
    a2+=6;
    System.out.println(a2);

    //3. Comparison/Relational op
    int a3,b3;
    boolean c3,d3,e3,f3;

    a3=35;
    b3=41;
    c3=a3>b3;//false //isko int c3 likhke 0 nhi la skte the jaise c++ mein kiya tha
    d3=a3<=b3;//true
    e3=a3!=b3;//true
    f3=a3==b3;//false
    System.out.println(c3);
    System.out.println(d3);
    System.out.println(e3);
    System.out.println(f3);


    //Logical op
     int p = 10, q = 20;

        System.out.println(p < q && p > 5);  // AND
        System.out.println(p > q || p < 15); // OR
        System.out.println(!(p < q));        // NOT


    //Bitwise op
    int m = 5, n = 3;

        System.out.println(m & n);  // Bitwise AND
        System.out.println(m | n);  // Bitwise OR
        System.out.println(m ^ n);  // Bitwise XOR
        System.out.println(~m);     // Bitwise complement
        System.out.println(m << 1); // Left shift
        System.out.println(m >> 1); // Right shift
        System.out.println(m >>> 1);// Unsigned right shift //???

    //this keyword
        allOperators obj = new allOperators();
        obj.display();


    //cast operator
    double num = 15.75;
    int result = (int) num;

    System.out.println("Typecast result: " + result);

    //instancof operator
        String str = "Java";

        System.out.println(str instanceof String);

    //String concatenation operator
    String first = "Hello";
    String second = "Java";

    String combined = first + " " + second;

    System.out.println(combined);
    }

    // Method to demonstrate this keyword
    void display() {
        int x = 50;

        System.out.println("Local x: " + x);//50
        System.out.println("Instance x: " + this.x);//100
        //this.x prints 100 because the this keyword explicitly refers to the current object (obj), bypassing the local variable x = 50 that hides it.
    }

    int x = 100;//An instance variable in Java is a non-static variable declared inside a class, but outside any method, constructor, or block
}
