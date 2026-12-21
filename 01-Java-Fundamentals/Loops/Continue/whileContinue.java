package Loops.Continue;

public class whileContinue {
    public static void main(String[] args) {
       
        int i=0;
        while(i<5)
        {
            i++; //isko continue ke phle likha kyuki warna i=2 pe jaane ke baad increment hota hi nhi aur infinite loop chalne lagta
            if(i==2)
            {
                System.out.println("Skipping for 2");
                continue;
            }

            System.out.println(i);
            System.out.println("Java is great");

            //i++;
        }

        System.out.println("Loop ends here");
    }
}
/*
Dry Run:

Initial value: i = 0

Iteration 1:
i < 5  →  0 < 5 (true)
i++    →  i becomes 1
i == 2 →  1 == 2 (false)

Output:
1
Java is great

Iteration 2:
i < 5  →  1 < 5 (true)
i++    →  i becomes 2
i == 2 →  2 == 2 (true)

Output:
Skipping for 2

continue executes → skips the remaining statements
of this iteration and moves to the next iteration.

Iteration 3:
i < 5  →  2 < 5 (true)
i++    →  i becomes 3
i == 2 →  3 == 2 (false)

Output:
3
Java is great

Iteration 4:
i < 5  →  3 < 5 (true)
i++    →  i becomes 4
i == 2 →  4 == 2 (false)

Output:
4
Java is great

Iteration 5:
i < 5  →  4 < 5 (true)
i++    →  i becomes 5
i == 2 →  5 == 2 (false)

Output:
5
Java is great

Loop termination:
i < 5  →  5 < 5 (false)

Loop exits.

Final output:
Loop ends here


IMPORTANT:
i++ is placed before continue so that i gets incremented
even when i == 2.

If i++ were placed after the if-continue block,
then when i becomes 2, continue would skip i++.
Consequently, i would remain 2 forever, causing an
infinite loop.
*/