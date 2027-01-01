import java.util.*;

public class HashSet_and_HashMap_basic {
    public static void main(String[] args) {
        Set<String>set=new HashSet<>();
        set.add("Meera");
        set.add("Tara");
        set.add("Ved");
        set.add("Jay");
        set.remove("Jay");

        System.out.println(set.contains("Meera"));//true

        Map<Integer, String>map=new HashMap<>();
        map.put(101, "Khushi");
        map.put(102, "Aastha");
        map.put(103, "Khushi");
        map.remove(103);

        System.out.println(map.containsKey(101));//true
        System.out.println(map.get(102));//Aastha
    }
}
