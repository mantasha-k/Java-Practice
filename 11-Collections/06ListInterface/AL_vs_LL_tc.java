/*
 * ARRAYLIST vs LINKEDLIST - TIME COMPLEXITY
 *
 * Operation                  ArrayList       LinkedList
 * ------------------------------------------------------
 * get(index)                 O(1)            O(N)
 * set(index, value)          O(1)            O(N)
 * add(element) at end        O(1)*           O(1)
 * add(index, element)        O(N)            O(N)
 * remove(index)              O(N)            O(N)
 * indexOf()                  O(N)            O(N)
 * contains()                 O(N)            O(N)
 * addFirst()                 O(N)            O(1)
 * removeFirst()              O(N)            O(1)
 * getFirst()/getLast()       O(1)            O(1)
 *
 * * ArrayList add(element) is amortized O(1).
 *
 * LinkedList: O(N) for indexed insertion/deletion
 * because traversal is required. Actual node insertion/
 * deletion takes O(1) once the node is located.
 */