import java.util.*;

public class Demo {
    public static void main(String[] args) {
        Collection<Integer> c = new ArrayList<>();

        c.add(1);
        c.add(2);
        c.add(3);


        // ==========================================
        // 1. BASIC QUERY OPERATIONS
        // ==========================================

        // size() - Returns the number of elements.
        System.out.println("Size: " + c.size()); // 3

        // isEmpty() - Checks whether the collection is empty.
        System.out.println("Is Empty: " + c.isEmpty()); // false

        // contains(Object o) - Checks whether an element exists.
        // Uses equals() for equality comparison.
        // ArrayList: O(N) | HashSet: O(1) average
        System.out.println("Contains 2: " + c.contains(2)); // true


        // ==========================================
        // 2. CONVERSION TO ARRAYS
        // ==========================================

        // toArray() - Converts the collection into an Object array.
        Object[] obj = c.toArray();

        System.out.println("\nObject Array:");
        for (Object o : obj) {
            System.out.println(o);
        }

        // toArray(T[] a) - Converts the collection into
        // an array of the specified type.
        // Useful when we need Integer[] instead of Object[].
        Integer[] arr = c.toArray(new Integer[0]);

        System.out.println("\nInteger Array:");
        for (Integer i : arr) {
            System.out.println(i);
        }

        //or
        // Integer[] arr2=new Integer[0];//0 size ka array mtlb koi memeory nhi lerha h...just for denotion
        // Integer[] arr=c.toArray(arr2);
        // for(Integer i:arr)
        // {
        //     System.out.println(i);
        // }


        // ==========================================
        // 3. BASIC MODIFICATION OPERATIONS
        // ==========================================

        // add(E e) - Adds an element to the collection.
        // Returns true if the collection is modified.
        // ArrayList allows duplicates, whereas HashSet does not.
        System.out.println("\nAdd 4: " + c.add(4)); // true

        // ArrayList allows duplicate elements.
        System.out.println("Add duplicate 4: " + c.add(4)); // true
        //[1, 2, 3, 4, 4]

        // remove(Object o) - Removes the first occurrence
        // of the specified element.
        // Returns true if an element was removed.
        System.out.println("Remove 2: " + c.remove(2)); // true
        System.out.println("Remove 7: " + c.remove(7)); // false

        System.out.println("Collection: " + c); // [1, 3, 4, 4]


        // ==========================================
        // 4. ITERATION
        // ==========================================

        // iterator() - Returns an Iterator to traverse
        // the collection.
        // Iterator provides hasNext(), next() and remove().

        System.out.println("\nUsing Iterator:");

        Iterator<Integer> it = c.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // // Enhanced for loop can also be used for traversal.
        // System.out.println("\nUsing Enhanced For Loop:");

        // for (Integer element : c) {
        //     System.out.println(element);
        // }


        // ==========================================
        // 5. BULK OPERATIONS
        // ==========================================

        // addAll(Collection<? extends E> c)
        // Adds all elements of the supplied collection.
        // ? extends E allows E or its subclasses.

        c.addAll(List.of(5, 6, 7, 8, 9));
        System.out.println("\nAfter addAll(): " + c);

        // containsAll(Collection<?> c)
        // Returns true if ALL elements of the supplied
        // collection are present in the current collection.

        System.out.println("Contains all [1, 3, 4]: "
                + c.containsAll(List.of(1, 3, 4))); // true

        // removeAll(Collection<?> c)
        // Removes all elements that are also present
        // in the supplied collection.
        // Think of it as a difference operation.

        Collection<Integer> c1 = new ArrayList<>(c);
        c1.removeAll(List.of(1, 3));

        System.out.println("After removeAll(): " + c1);

        // retainAll(Collection<?> c)
        // Retains only the elements that are also present
        // in the supplied collection.
        // Think of it as an INTERSECTION operation.

        c.retainAll(List.of(3, 7));

        System.out.println("After retainAll(): " + c); // [3, 7]

        // clear() - Removes all elements from the collection.
        c.clear();

        System.out.println("After clear(): " + c); // []


        // ==========================================
        // 6. ARRAYLIST VS HASHSET
        // ==========================================

        // // ArrayList allows duplicate elements.
        // Collection<Integer> list = new ArrayList<>();

        // list.add(10);
        // list.add(20);
        // list.add(10);

        // System.out.println("\nArrayList: " + list); // [10, 20, 10]

        // // HashSet does not allow duplicate elements.
        // // add() returns false when a duplicate is encountered.
        // Collection<Integer> set = new HashSet<>();

        // System.out.println("\nHashSet:");
        // System.out.println(set.add(10)); // true
        // System.out.println(set.add(20)); // true
        // System.out.println(set.add(10)); // false

        // System.out.println("HashSet: " + set);


        // ==========================================
        // 7. IMPORTANT OBJECT CLASS METHODS
        // ==========================================

        // equals() and hashCode() originate from Object.
        //
        // Collection implementations provide appropriate
        // implementations of these methods.
        //
        // HASHCODE CONTRACT:
        // If two objects are equal according to equals(),
        // they MUST have the same hashCode().
        //
        // The reverse is NOT guaranteed.
        //
        // Whenever equals() is overridden in a custom class,
        // hashCode() should also be overridden.
    }
}

/*
//Conceptual View

public interface Collection<E> extends Iterable<E> {
    int size();
    boolean isEmpty();
    boolean contains(Object o);
    Iterator<E> iterator();
    Object[] toArray();
    <T> T[] toArray(T[] a);
    boolean add(E e);
    boolean remove(Object o);
    boolean containsAll(Collection<?> c);
    boolean addAll(Collection<? extends E> c);
    boolean removeAll(Collection<?> c);
    boolean retainAll(Collection<?> c);
    void clear();
    boolean equals(Object o);
    int hashCode();

    //modern Java methods-->inhe default banana hi pdega koi bhi Interface me method introduce krte time kyuki old java ka code jo ki unn interfaces ko use kr rha hai ussme new wala method override nhi kiya hua hoga...toh wo destroy nhi hona chahiye old code

    default boolean removeIf(Predicate<? super E> filter)---> after fncnl interface--->lambdas
    default Spliterator<E> spliterator()-->while streams
    default Stream<E> stream()-->""
    default Stream<E> parallelStream()-->""
}
*/