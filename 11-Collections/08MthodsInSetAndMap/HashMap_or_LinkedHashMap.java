import java.util.*;

public class HashMap_or_LinkedHashMap {
    public static void main(String[] args) {
    //Constructors for HashMap or LinkedHashMap

    //Empty Constructor
    Map<Integer, String> map= new HashMap<>();//16 capacity by default

    //Initial Capacity
    Map<Integer, String> map2=new HashMap<>(100);
    
    //Initial Capacity, Load Factor
    Map<Integer, String> map3=new HashMap<>(100,0.8f);

    //Using another collection
    Map<Integer, String> map4= new HashMap<>(Map.of(101, "Mantasha"));
    //or
    //Map<Integer, String> map4= new HashMap<>(map3);
    }

}
