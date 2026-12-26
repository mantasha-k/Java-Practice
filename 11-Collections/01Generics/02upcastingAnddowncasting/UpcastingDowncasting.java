public class UpcastingDowncasting{
    public static void main(String[] args) {
        //Upcasting
        String s="Hello";
        Object obj=s;

        System.out.println(obj);// Although obj is an Object reference, it points to a String object.
                                // println() prints its string representation using toString().
        
        //Downcasting
        Object obj2="Mantasha";
        //String s2=obj2;//Type mismatch: cannot convert from Object to String-->compile time error
        String s2=(String)obj2;
        System.out.println(s2);

        //dangerous downcasting
        Object obj3=7;
        String s3=(String)obj3;//Exception in thread "main" java.lang.ClassCastException: class java.lang.Integer cannot be cast to class java.lang.String -->runtime error
    }
}