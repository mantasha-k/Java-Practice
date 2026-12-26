public class NonGenericClassWith2Parameters {
    public static void main(String[] args) {
        Pair p1=new Pair(2,3);

        System.out.println(p1.first+" , "+p1.second);
    }
}

class Pair
{
    int first, second;

    Pair(int first, int second)
    {
        this.first=first;
        this.second=second;
    }
}