import java.util.*;

public class TreeMap_code {
    public static void main(String[] args) {
        TreeMap<Integer, String>map=new TreeMap<>();
        map.put(101, "Khushi");
        map.put(102, "Aastha");
        map.put(103, "Anushree");

        //SortedMap interface
        //Keys unique hain
        System.out.println(map.firstKey());//101
        System.out.println(map.lastKey());//103

        //So, Entries bhi unique hain
        System.out.println(map.firstEntry());//101=Khushi
        System.out.println(map.lastEntry());//103=Anushree

        System.out.println(map.headMap(103));//{101=Khushi, 102=Aastha}
        System.out.println(map.tailMap(102));//{102=Aastha, 103=Anushree}
        System.out.println(map.subMap(101,103));//[101,103)//{101=Khushi, 102=Aastha}

        //NavigableMap interface
        System.out.println(map.lowerKey(102));//101
        System.out.println(map.lowerEntry(102));//101=Khushi

        System.out.println(map.pollFirstEntry());//101=Khushi
        System.out.println(map);//{102=Aastha, 103=Anushree}

        map.put(104, "Kashish");

        System.out.println(map.descendingMap());//{104=Kashish, 103=Anushree, 102=Aastha}

        System.out.println(map.headMap(103, true));//{102=Aastha, 103=Anushree}

        System.out.println(map.subMap(102, true, 104, false));//{102=Aastha, 103=Anushree}
    }
}
