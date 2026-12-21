//declared inside a class but outside methods using static keyword

//only one shared copy exists for the class, regardless of no. of objects

//gets a default value if not explicitly initialised

//Example 1: Static variable shared by all objects
package Variables.Static_Var;

class classOrStaticVar {
    int rollNo;//instance var--> each obj will have its own copy
    static String college = "Amity University";

    classOrStaticVar(int r) {
        rollNo = r;
    }

    void display() {
        System.out.println(rollNo + " " + college);
    }

    public static void main(String[] args) {
        classOrStaticVar s1 = new classOrStaticVar(101);
        classOrStaticVar s2 = new classOrStaticVar(102);

        s1.display();
        s2.display();
    }
}