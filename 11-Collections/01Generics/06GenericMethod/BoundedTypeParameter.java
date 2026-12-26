public class BoundedTypeParameter {
    public static void main(String[] args) {
        Box<Number> b=new Box<>();//ok
        //Box<String> b2=new Box<>();//not ok//Bound mismatch
         b.value=5;
         b.printDouble();
    }
}

//generics-->T can be anything
//bounds in generic
//upper bound-->T is atleast Number or its subtype
class Box<T extends Number>{//T ya toh Number ya toh uska child class hoga
    T value;

    public void printDouble()
    {
        System.out.println(value.doubleValue());
    }
}
