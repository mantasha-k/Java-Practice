//u cant replace <T> by <?>
public class Demo9 {
    public static void main(String[] args) {
        Box<String> b1=new Box<>();
    }

    public static <T> void fun(T a, T b)//T=Type parameter
    //public static <?> void fun(? a, ? b)
    {

    }
}

class Box<T>
//class Box<?>//Syntax error on token "?", Identifier expected
//compile time error
{
    T value;
    //? value;
}

// <T> vs <?>