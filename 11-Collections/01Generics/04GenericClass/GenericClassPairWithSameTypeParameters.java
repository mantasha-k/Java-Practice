public class GenericClassPairWithSameTypeParameters {
    public static void main(String[] args) {
        Pair<Integer> p1=new Pair<>(2,3);
        System.out.println(p1.first+" , "+p1.second);

        Pair<String> p2=new Pair<>("Mantasha","K");
        System.out.println(p2.first+" , "+p2.second);
    }
}

//generic class 
class Pair<T>
{
    T first;
    T second;

    Pair(T first, T second)
    {
        this.first=first;
        this.second=second;
    }
}