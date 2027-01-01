import java.util.*;

public class HashMap_code
{
    public static void main(String[] args) {
        //RollNo, Name
        Map<Integer,String>map=new HashMap<>();
        map.put(101, "Aastha");
        map.put(102, "Anushree");
        map.put(103, "Anushka");

        System.out.println(map.size());//3
        System.out.println(map.isEmpty());//false

        System.out.println(map.containsKey(101));//true//O(1)-->direct right bucket me jayega with help of hashing
        System.out.println(map.containsValue("Anushree"));//true//O(N)--> Har bucket ke multiple nodes me jake dekhna padega

        System.out.println(map.get(101));//Aastha
        System.out.println(map.get(131));//null

        System.out.println(map.put(104, "Kashish"));//null-->key is inserted
        System.out.println(map.put(103, "Prachi"));//Anushka--> duplicate key was found so old value returned

        System.out.println(map);//{101=Aastha, 102=Anushree, 103=Prachi, 104=Kashish}//103 is updated with new value

        System.out.println("Remove:-");
        System.out.println(map.remove(101));//returns Aastha
        System.out.println(map.remove(131));//returns null

        Map<Integer,String>map2=new HashMap<>();
        map.putAll(map2);

        // map.clear();
        // System.out.println(map);//{}

        //khali get(), put(), putAll() naye methods the other than in set

       Set<Integer> set= map.keySet();
       System.out.println(set);//[102, 103, 104]

       Collection <String> c=map.values();//.valueSet() issiliye nhi h kyuki values toh repeat bhi ho skti
       System.out.println(c);//[Anushree, Prachi, Kashish]

       Set <Map.Entry<Integer, String>> entries=map.entrySet();//Map interface ke andr subinterface hai Entry//Entry is a key, value pair
        System.out.println(entries);//[102=Anushree, 103=Prachi, 104=Kashish]

    System.out.println(map.getOrDefault(102, "Unknown"));//Anushree
    System.out.println(map.getOrDefault(117, "Unknown"));//Unknown

    System.out.println(map.putIfAbsent(103, "Mantasha"));//Prachi//tb hi put krega value ko agar 103 exist nhi krta h(absent hai) ya mapped to null hai...but yahan 103 exist krta h
    System.out.println(map);//{102=Anushree, 103=Prachi, 104=Kashish}

    // put() --> inserts a new entry or replaces the value of an existing key.
    // putIfAbsent() --> inserts only if the key is absent or mapped to null;
    //                   does not replace an existing non-null value.
    

    map.remove(103, "Mantasha");//agar 103, Mantasha exist krti hai then remove it...no removal here
    System.out.println(map);//{102=Anushree, 103=Prachi, 104=Kashish}
    map.remove(103, "Prachi");//yes, here its removed
    System.out.println(map);//{102=Anushree, 104=Kashish}

    map.replace(102, "Mantasha");//agar 102 exist krta hoga toh usme value replace krdega
    System.out.println(map);//{102=Mantasha, 104=Kashish}

    map.replace(107,"Meera");//doesnt put any new key agar 107 nhi exist kr rha toh, jo ki nhi kr rha....agar puts() krte toh wo new key daal deta

    map.replace(102,"Mantasha", "Ankit");//102 me new value tb hi daalega agar uski old value as given hogi
    //(key, old value, new value)
    System.out.println(map);//{102=Ankit, 104=Kashish}

    Set<Map.Entry<Integer, String>>entries2=map.entrySet();
    for(Map.Entry<Integer, String> element: entries2)
    {
        Integer key=element.getKey();
        String value=element.getValue();
        System.out.println(key+"->"+value);
    }
    // 102->Ankit
    // 104->Kashish

    Map<Integer, String>map3=Map.of(101, "Khushi", 102, "Bhakti");//immutable map
    //map3.put(103, "Mantasha");//UnsupportedOperationException
    }
}