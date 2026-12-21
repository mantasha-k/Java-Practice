package Ways_to_print;

public class code {
    public static void main(String[] args) {
        int a = 6;
        float b = 5.6454f;

        //1-> no new line
        //System.out.print(a);

        //2->newline at end
        //System.out.println(a);

        //3-> Prints formatted output. Does not automatically add a newline.
        //System.out.printf("The value of a is %d and value of b is %f", a, b);//6, 5.6454

        //4-> Controlling decimal places WITH rounding
        //System.out.printf("The value of a is %d and value of b is %.2f", a, b);//6, 5.65...rounded off to 2 decimal places

        //5
        //System.out.format() is same as System.out.printf()
    }
}
