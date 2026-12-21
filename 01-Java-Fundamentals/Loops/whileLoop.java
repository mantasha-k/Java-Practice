//synatx same as c++

//but cant put a non-boolean as a condn in java [condition must evaluate strictly to the primitive boolean type (true or false)]

/*
wrong in java, right in c++ --->
while(1) or while(24)
{
}

same thing for for-loop
for(; 24; ) causes a compilation error (incompatible types: int cannot be converted to boolean)
*/
package Loops;

public class whileLoop {
    public static void main(String[] args)
    {
        int i=1;
        while(i<=10)
        {
            System.out.println(i*10);
            i++;
        }
    }
}
