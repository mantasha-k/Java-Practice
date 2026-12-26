//declared inside a class but outside methods using statric keyword

//only one shared copy exists for the class, regardless of no. of objects

//gets a default value if not explicitly initialised

//Example 1: Static variable shared by all objects

class classOrStaticVar_KW {
    int rollNo;//instance var--> each obj will have its own copy
    static String college = "Amity University";

    classOrStaticVar_KW(int r) {
        rollNo = r;
    }

    void display() {
        System.out.println(rollNo + " " + college);
    }

    public static void main(String[] args) {
        classOrStaticVar_KW s1 = new classOrStaticVar_KW(101);
        classOrStaticVar_KW s2 = new classOrStaticVar_KW(102);

        s1.display();
        s2.display();
    }
}