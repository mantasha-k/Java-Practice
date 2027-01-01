import java.util.*;

public class TreeSet_code {

    public static void main(String[] args) {
    //Constructors

    //Empty constructor
    TreeSet<Integer>set=new TreeSet<>();

    //Ye array of buckets toh use kr nhi rha so initial capacity ya phir load factor dene ka no sense

    //Using another collection
    //TreeSet<Integer>set2=new TreeSet<>(List.of(2,5,7,9));

    set.add(80);
    set.add(23);
    set.add(10);
    set.add(90);
    set.add(50);

    //SortedSet interface -->O(logn)
    System.out.println(set.first());//10
    System.out.println(set.last());//90
    //BST-->leftest most node-->smallest
    //rightest most node--> largest

    System.out.println(set.headSet(80));//wo saare elements jo 80 se strictly less hain//[10, 23, 50]
    System.out.println(set.tailSet(80));//wo saare elements jo 80 se bade hain, ya 80 ke barabar hain//[80, 90]
    System.out.println(set.subSet(23,80));//[fromElement, toElement)//[23, 50]

    //NavigableSet
    System.out.println(set.lower(80));//50//greatest element less than 80

    System.out.println(set.floor(80));//80//greatest element less than or equal to 80
    System.out.println(set.floor(81));//80

    System.out.println(set.lower(10));//null
    System.out.println(set.floor(10));//10

    ////
    System.out.println(set.higher(23));//50//smallest no. greater than 23
    System.out.println(set.ceiling(80));//80//smallest no. greater than or equal 80

    ////
    System.out.println(set);//[10, 23, 50, 80, 90]
    System.out.println(set.pollFirst());//10//sirf sbse chhota no. return nhi krega blki usko nikal bhi dega 
    System.out.println(set);//[23, 50, 80, 90]
    System.out.println(set.pollLast());//90
    System.out.println(set);//[23, 50, 80]

    System.out.println(set.descendingSet());//[80, 50, 23]

    Iterator it=set.descendingIterator();
    while(it.hasNext())
    {
        System.out.print(it.next()+" ");
    }//80 50 23

    TreeSet<Integer>set3=new TreeSet<>();
    set3.add(80);
    set3.add(23);
    set3.add(10);
    set3.add(90);
    set3.add(50);

    System.out.println();
    System.out.println(set3.headSet(80,true));//80 ke niche wale including 80//[10, 23, 50, 80]
    System.out.println(set3.tailSet(80, false));//[90]
    System.out.println(set.subSet(10, false, 80, true));//[23, 50, 80]
    }
    
}
