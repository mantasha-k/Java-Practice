import java.util.*;

public class ListDemo {
    public static void main(String[] args) {

        // ==========================================
        // 1. LIST INTERFACE - BASIC OPERATIONS
        // ==========================================

        // List maintains insertion order and allows duplicates.
        // ArrayList is one of the concrete implementations.

        List<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list); // [1, 2, 3]

        // Accessing elements
        System.out.println(list.get(1)); // 2

        // Replaces the element at the specified index.
        // Does not shift other elements.
        list.set(1, 7);
        System.out.println(list); // [1, 7, 3]

        // Inserting at a particular index.
        // Elements from that index onwards shift right.
        list.add(1, 5);
        System.out.println(list); // [1, 5, 7, 3]

        // add(E e) adds at the end.
        list.add(9);
        System.out.println(list); // [1, 5, 7, 3, 9]

        // Adding an entire collection at a particular index.
        list.addAll(0, List.of(10, 20));
        System.out.println(list); // [10, 20, 1, 5, 7, 3, 9]

        // Removing by index.
        list.remove(0);
        System.out.println(list); // [20, 1, 5, 7, 3, 9]

        // Removing by value.
        // Use Integer.valueOf() to avoid the index overload.
        list.remove(Integer.valueOf(5));
        System.out.println(list); // [20, 1, 7, 3, 9]


        // ==========================================
        // 2. SEARCHING AND OTHER LIST METHODS
        // ==========================================

        list.add(7); // Duplicate elements are allowed.

        System.out.println(list.indexOf(7));     // First occurrence
        System.out.println(list.lastIndexOf(7)); // Last occurrence

        System.out.println(list.contains(3)); // true
        System.out.println(list.contains(50)); // false

        System.out.println(list.size()); // Number of elements
        System.out.println(list.isEmpty()); // false

        System.out.println(list);//[20, 1, 7, 3, 9, 7]
        // subList(fromIndex, toIndex)
        // fromIndex is inclusive; toIndex is exclusive.
        System.out.println("Sublist is "+list.subList(1, 4));

        // Removing elements that satisfy a condition.
        list.removeIf(n -> n % 2 == 0);
        System.out.println(list);//[1, 7, 3, 9, 7]

        // Removes all elements.
        // list.clear();


        // ==========================================
        // 3. LIST ITERATOR
        // ==========================================

        List<Integer> nums = new ArrayList<>(
            List.of(13, 17, 1, 7, 3, 7)
        );

        // Forward traversal.
        ListIterator<Integer> it = nums.listIterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }// 13 17 1 7 3 7

        System.out.println();

        // Starting traversal from index 3.
        ListIterator<Integer> it2 = nums.listIterator(3);
        while (it2.hasNext()) {
            System.out.print(it2.next() + " ");
        }// 7 3 7

        System.out.println();

        // Backward traversal.
        // Start at size() to include the last element.
        ListIterator<Integer> it3 = nums.listIterator(nums.size());
        while (it3.hasPrevious()) {
            System.out.print(it3.previous() + " ");
        }// 7 3 7 1 17 13

        System.out.println();

        // Previous index.
        ListIterator<Integer> it4 = nums.listIterator(nums.size());
        while (it4.hasPrevious()) {
            System.out.print(it4.previousIndex() + " ");
            it4.previous();
        }// 5 4 3 2 1 0


        // ==========================================
        // 4. MODIFYING LIST THROUGH LISTITERATOR
        // ==========================================

        List<Integer> values = new ArrayList<>(
            List.of(10, 20, 30)
        );

        ListIterator<Integer> iter = values.listIterator();
        // while(iter.hasNext())
        //     System.out.println(iter.next()+" ");//[10, 20, 30]

        System.out.println();
        System.out.println("List after modification is: ");
        while (iter.hasNext()) {
            int x = iter.next();

            if (x == 20) {
                iter.set(25);  // Replaces last returned element.
                iter.add(27);  // Inserts after last returned element.
            }
        }
        System.out.println(values); // [10, 25, 27, 30]

        // Iterator allows remove(), but not add() or set().
        // ListIterator supports next(), previous(), add(), set() and remove().

        // Structural modification "directly through the list" while iterating can cause ConcurrentModificationException.
        // Use iterator methods to modify safely.


        // ==========================================
        // 5. IMMUTABLE / UNMODIFIABLE LISTS
        // ==========================================

        // List.of() creates an unmodifiable list.
        List<Integer> list2 = List.of(1, 2, 3, 4, 5);
        System.out.println(list2);
        // list2.add(6);
        // list2.set(0, 10);
        // Both throw UnsupportedOperationException.

        // List.copyOf() creates an unmodifiable copy.
        List<Integer> list3 = List.copyOf(list2);
        System.out.println(list3);
        // list3.add(9); // UnsupportedOperationException

        // Note: List.of() and List.copyOf() do not allow null.
        /*
        List<Integer> list1 = List.of(1, 2, null, 4);
        //or
        List<Integer> list2 = List.copyOf(
            Arrays.asList(1, 2, null, 4)
        );
        // Throws NullPointerException
        */

        // ==========================================
        // 6. ARRAYLIST-SPECIFIC METHODS
        // ==========================================

        ArrayList<Integer> arr = new ArrayList<>(4);

        arr.add(10);
        arr.add(20);
        arr.add(30);

        // Capacity is at least the specified value.
        // Does not change the list's size.
        arr.ensureCapacity(100);

        System.out.println(arr.size()); // 3

        // Reduces capacity to current size.
        arr.trimToSize();

        // These methods belong to ArrayList, not the List interface.


        // ==========================================
        // 7. LINKEDLIST
        // ==========================================

        LinkedList<Integer> ll = new LinkedList<>();

        ll.add(10);
        ll.add(20);
        ll.add(30);

        // List operations work on LinkedList too.
        ll.add(1, 15);
        System.out.println(ll); // [10, 15, 20, 30]

        System.out.println(ll.get(2)); // 20
        ll.set(2, 25);

        // SequencedCollection methods (Java 21+).
        ll.addFirst(5);
        ll.addLast(40);

        System.out.println(ll); // [5, 10, 15, 25, 30, 40]

        System.out.println(ll.getFirst()); // 5
        System.out.println(ll.getLast());  // 40

        ll.removeFirst();
        ll.removeLast();

        System.out.println(ll); // [10, 15, 25, 30]

        // LinkedList also implements Deque.
        // It can be used as a Queue or Stack.
    }
}
