//declared inside method, constructor or block

//accessible only within its applicable scope

//MUST be initialised before use, no default value assigned

package Variables.Local_Var;

public class localVar {

    void display()
    {
        int marks=95;
        System.out.println(marks);
    }
    public static void main(String[] args) {
        localVar lv=new localVar();
        lv.display();
    }
}
