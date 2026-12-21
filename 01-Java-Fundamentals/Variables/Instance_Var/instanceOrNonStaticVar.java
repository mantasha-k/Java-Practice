//declared inside a class but outside methods WITHOUT using static keyword

//each object has its own seperate copy

//gets a default value if not explicitly initialised
package Variables.Instance_Var;

public class instanceOrNonStaticVar {

    // Instance variables (non-static)
    int age;
    String name;

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        // Creating first object
        instanceOrNonStaticVar s1 = new instanceOrNonStaticVar();

        s1.name = "Tara";
        s1.age = 21;

        // Creating second object
        instanceOrNonStaticVar s2 = new instanceOrNonStaticVar();

        s2.name = "Ved";
        s2.age = 22;

        s1.display();
        s2.display();
    }
}