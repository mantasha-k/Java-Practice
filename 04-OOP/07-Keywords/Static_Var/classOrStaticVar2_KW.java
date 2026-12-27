//Example 2: Accessing a static variable using the class name

class classOrStaticVar2_KW {
    static int count = 0;

    classOrStaticVar2_KW() {
        count++;
    }

    int getCount() {
        return count;
    }

    public static void main(String[] args) {
        classOrStaticVar2_KW c1 = new classOrStaticVar2_KW();
        System.out.println(c1.getCount());//1...using obj

        classOrStaticVar2_KW c2 = new classOrStaticVar2_KW();
        System.out.println(c2.getCount());//2

        classOrStaticVar2_KW c3 = new classOrStaticVar2_KW();
        System.out.println(c3.getCount());//3

        System.out.println();
        System.out.println(classOrStaticVar2_KW.count);//3...using the class name

        System.out.println();
        System.out.println(c1.getCount());//ab koi bhi obj se call kro...3 hi ayega
    }
}