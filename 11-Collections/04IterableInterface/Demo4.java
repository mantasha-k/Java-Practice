import java.util.Iterator;

public class Demo4 {
    public static void main(String[] args) {
        String[] names={"Meera", "Jay", "Bunny", "Tara"};

        NameContainer container=new NameContainer(names);

        //Enhanced for loop OR For each loop
        for(String name:container)
        {
            System.out.println(name);
        }
        
    }
}

class NameContainer implements Iterable<String>
{
    private String[] names;
    private int size;

    NameContainer(String[] names)
    {
        this.names=names;
        this.size=this.names.length;
    }

    //get(name), set(name), insert(name)

    @Override
    public Iterator<String> iterator()
    {
        return new Iterator<String>()
    {
        private int pos=0;

        @Override
        public boolean hasNext()
        {
            return pos<size;
        }

        @Override
        public String next()
        {
            return names[pos++];
        }
    };
    }
}

