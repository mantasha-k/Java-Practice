import java.util.*;

public class IteratorKaRemoveMethod
{
    public static void main(String[] args) {
        Collection<Integer>c=new ArrayList<>();

        c.add(10);
        c.add(20);
        c.add(30);
        c.add(40);
        c.add(50);

        Iterator<Integer> it=c.iterator();

        while(it.hasNext())
        {
            System.out.println(it.next());
            it.remove();
        }
    }
}

/*
Initial collection:
10, 20, 30, 40, 50
it
(last returned element = none)

Iteration 1:
it.hasNext() --> YES
it.next() --> returns 10, iterator moves ahead
                but remembers 10 as last returned element

10, 20, 30, 40, 50
    it
    ^
    last returned element = 10

print(10)
it.remove() --> removes the last returned element (10),
                NOT the element at current iterator position.

Now: 20, 30, 40, 50
     it


Iteration 2:
it.hasNext() --> YES
it.next() --> returns 20, iterator moves ahead
                but remembers 20 as last returned element

20, 30, 40, 50
    it
    ^
    last returned element = 20

print(20)
it.remove() --> removes 20.

Now: 30, 40, 50
     it


Iteration 3:
it.hasNext() --> YES
it.next() --> returns 30, iterator moves ahead
                remembers 30 as last returned element

30, 40, 50
    it
    ^
    last returned element = 30

print(30)
it.remove() --> removes 30.

Now: 40, 50
     it


Iteration 4:
it.hasNext() --> YES
it.next() --> returns 40, iterator moves ahead
                remembers 40 as last returned element

40, 50
    it
    ^
    last returned element = 40

print(40)
it.remove() --> removes 40.

Now: 50
     it


Iteration 5:
it.hasNext() --> YES
it.next() --> returns 50, iterator moves ahead
                remembers 50 as last returned element

50
    it
    ^
    last returned element = 50

print(50)
it.remove() --> removes 50.

Now: empty collection
     it


Iteration 6:
it.hasNext() --> NO
Exit while loop.


Output:
10
20
30
40
50

Final collection: []
*/



