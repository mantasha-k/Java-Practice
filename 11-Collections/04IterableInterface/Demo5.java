//to show that for each loop bhi whi kaam kr rha hai jo phle wala kr rha tha
import java.util.Iterator;

public class Demo5 {
    public static void main(String[] args) {
        String[] names={"Meera", "Jay", "Bunny", "Tara"};

        NameContainer container=new NameContainer(names);

        for(String name:container)//Can only iterate over an array or an instance of java.lang.Iterable
        {
            System.out.println(name);
        }
        
    }
}

class NameContainer 
//implements Iterable<String>
{
    private String[] names;
    private int size;

    NameContainer(String[] names)
    {
        this.names=names;
        this.size=this.names.length;
    }

    //get(name), set(name), insert(name)

    // @Override
    // public Iterator<String> iterator()
    // {
    //     return new Iterator<String>()
    // {
    //     private int pos=0;

    //     @Override
    //     public boolean hasNext()
    //     {
    //         return pos<size;
    //     }

    //     @Override
    //     public String next()
    //     {
    //         return names[pos++];
    //     }
    // };
    //}
}

