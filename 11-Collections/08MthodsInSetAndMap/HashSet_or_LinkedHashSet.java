import java.util.*;

public class HashSet_or_LinkedHashSet {
    //Constructors of HashSet/ LinkedHashSet---> LinkedHashSet me bhi same 

    //Empty Constructor
    Set<Integer> set= new HashSet<>();//16 capacity by default

    //Initial Capacity
    Set<Integer> set2=new HashSet<>(100);
    
    //Initial Capacity, Load Factor
    Set<Integer> set3=new HashSet<>(100,0.8f);

    //Using another collection
    Set<Integer> set4= new HashSet<>(List.of(7,14,21,28,35,42,49,56,63));


}
