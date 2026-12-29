//optimised->internal class kbhi use nhi hone wali h dubara..issiliye iss class ko replace krdo using anonymous class
import java.util.Iterator;

public class Demo3 {
    public static void main(String[] args) {
        String[] names={"Meera", "Jay", "Bunny", "Tara"};

        NameContainer container=new NameContainer(names);

        Iterator<String>it=container.iterator();

        while(it.hasNext())
        {
            System.out.println(it.next());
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

/*
An anonymous class is a class that:
1. Is declared and instantiated at the same time.
2. Does not have a name.
3. Is generally used when you need a class implementation only once.

4. It can implement an interface or extend a class.
5. Syntax: new InterfaceName() { ... }; or new ClassName() { ... };.
6. It can access members of the enclosing class.


Part 1: new Iterator<String>()
- Iterator<String> is an interface.
- Normally, you cannot create an object directly from an interface.
- But here, Java creates an anonymous class that implements this interface and instantiates it.


Part 2: { }
This is the class body.
Inside these braces, you provide implementations of the interface's abstract methods.


Part 3: ;
The semicolon terminates the statement that creates and returns the anonymous class object.

new Iterator<String>() { ... };
This does NOT mean you are creating an object of the Iterator interface.
You are creating an object of an unnamed class that implements Iterator<String>.
*/
