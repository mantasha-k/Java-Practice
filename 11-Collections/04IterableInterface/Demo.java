// import java.util.ArrayDeque;
// import java.util.ArrayList;
// import java.util.Collection;
// import java.util.HashSet;
// import java.util.Iterator;
// import java.util.LinkedList;
// import java.util.List;
// //warna seedhe sb import krwa lo
// //import java.util.*;
// import java.util.TreeSet;

// public class Demo
// {
//     public static void main(String[] args) {
//         // List<Integer>list=new ArrayList<>();//ok
//         // List<Integer>list=new LinkedList<>();//ok
//         // list.add(10);
//         // list.add(20);
//         // list.add(30);
//         // list.add(40);
//         // list.add(50);

//         //OR
//         //Collection<Integer>c=new LinkedList<>();//ok
//         //Collection<Integer>c=new ArrayDeque<>();//FIFO//ok
//         Collection<Integer>c=new TreeSet<>();//implements BST//ok
//         //Collection<Integer>c=new HashSet<>();//ok
//         /*
//         HashSet se bs sorted order me nhi ayega o/p....kyuki HashSet hashes ke basis pe store krta hai, taki wo inko optimised tarike se store kr skte...taki jb hum iss se pucche ki c.get(10) toh ye O(1) time me yes ans de paye
//         50
//         20
//         40
//         10
//         30
//         */
//         c.add(10);
//         c.add(20);
//         c.add(30);
//         c.add(40);
//         c.add(50);

//         //Iterator<Integer> it=list.iterator();//ArrayList overrides iterator() jo ki originally Iterator me tha//ok
//         Iterator<Integer> it=c.iterator();//ok

//         while(it.hasNext())
//         {
//             System.out.println(it.next());
//         }
//     }
// }

// //10, 20, 30, 40, 50
// //it(hasNext-->yes), 10, 20, 30, 40, 50
// //print(10)---> now, 10, it(hasNext-->yes),20,30,40,50
// //print(20)---> now, 10,20,it,30,40,50
// //print(30)---> now, 10,20,30,it,40,50
// //print(40)---> now, 10,20,30,40,it,50
// //print(50)---> now, 10,20,30,40,50,it(hasNext-->no)-->out of while loo


// //in LL: 10->20->30->40->50

import java.util.*;

public class Demo
{
    public static void main(String[] args) {
        Collection<Integer>c=new ArrayList<>();

        c.add(10);
        c.add(20);
        c.add(30);
        c.add(40);
        c.add(50);

        // Iterator<Integer> it=c.iterator();

        // while(it.hasNext())
        // {
        //     System.out.println(it.next());
        // }

        for(Integer element:c)
        {
            System.out.println(element);
        }
    }
}