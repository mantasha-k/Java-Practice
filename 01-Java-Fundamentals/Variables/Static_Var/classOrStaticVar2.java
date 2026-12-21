//Example 2: Accessing a static variable using the class name

class classOrStaticVar2 {
    static int count = 0;

    classOrStaticVar2() {
        count++;
    }

    int getCount() {
        return count;
    }

    public static void main(String[] args) {
        classOrStaticVar2 c1 = new classOrStaticVar2();
        System.out.println(c1.getCount());//1...using obj

        classOrStaticVar2 c2 = new classOrStaticVar2();
        System.out.println(c2.getCount());//2

        classOrStaticVar2 c3 = new classOrStaticVar2();
        System.out.println(c3.getCount());//3

        System.out.println();
        System.out.println(classOrStaticVar2.count);//3...using the class name

        System.out.println();
        System.out.println(c1.getCount());//ab koi bhi obj se call kro...3 hi ayega
    }
}