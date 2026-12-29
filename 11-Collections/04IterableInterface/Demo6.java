import java.util.*;

public class Demo6
{
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        Iterator<Integer> it=list.iterator();

        //jb mai apne list me traverse kr rhi hu using iterator it, tb hi maine apne list ko modify krdiya...agar aisa hoga toh iterator bolega ki mai iss loop me loop-thru nhi kr skta kyuki ye list override(change) ho chuki hai

        //set me imagine kro ki ho skta hai ki usne 3 print krdiya ho then aap remove krwa rhe ho 3 ko...so iterator doesnt know how to deal with it
        while(it.hasNext())
        {
            int value=it.next();

            if(value==3)
            {
                list.remove(value);
            }
            System.out.println(it.next());
        }

    }
}

/*
shown o/p as per tutorial--->
1
2
3
ConcurrentModificationException-> Fail Fast

Notice that we are using remove() method of List and not of Iterator and hence the exception. Iterator's remove() method does not take any args and remove last traversed element and is safe.
*/

