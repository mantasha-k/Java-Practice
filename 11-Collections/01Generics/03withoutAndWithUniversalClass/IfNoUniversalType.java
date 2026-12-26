public class IfNoUniversalType {
    public static void main(String[] args) {
        Box b1=new Box(10);
        System.out.println(b1.getValue());
    }
}

class Box
{
    private int value;

    Box(int value)
    {
        this.value=value;
    }

    public int getValue()
    {
        return value;
    }
    
    public void setValue(int value)
    {
        this.value=value;
    }
}

class Box2
{
    String value;
}

class Box3
{
    double value;
}
//aise toh hr datatype store krwane keliye alag alag class banani pdegi
