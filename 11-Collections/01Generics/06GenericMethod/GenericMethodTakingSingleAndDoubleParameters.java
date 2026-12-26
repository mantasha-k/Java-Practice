public class GenericMethodTakingSingleAndDoubleParameters {
    public static void main(String[] args) {

        String y= getResult("Hello");
        System.out.println(y);

        Integer x= getResult(31);
        System.out.println(x);

        // String m= getResult(31);//Type mismatch: cannot convert from Integer to String//compile time error
        // System.out.println(x);

        //String m= (String)getResult(31);//Cannot cast from Integer to String//compile time error

        printPair(7, "Mantasha");
        printPair(7, 31);
        //type inference--> java khudse type infer kr leta h thru value

    }


    public static <T> T getResult(T x)
    {
        return x;
    }

    public static <T,U> void printPair(T first, U second)
    {
        System.out.println(first+" , "+second);
    }
}

//generic method
//syntax
//<T> returnType methodName(T parameter)
// {

// }

