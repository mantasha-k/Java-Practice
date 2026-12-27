class MyMainEmployee {
    private int id;
    private String name;

    //default/ no argument constructor
    public MyMainEmployee() {
        this.id = 45;
        this.name = "your-name-here";
    }

    //overloaded constructor--> single parameter
    public MyMainEmployee(String myName) {
        this.id = 7; 
        this.name = myName;
    }

    //overloaded constructor--> two parameters
    public MyMainEmployee(String myName, int myID) {
        this.id = myID;
        this.name = myName;
    }

    //getters and setters
    public String getName() {
        return name;
    }

    public int getID() {
        return id;
    }

    public void setName(String n) {
        this.name = n;
    }

    public void setID(int i) {
        this.id = i;
    }
}

public class constructorOverloading{
    public static void main(String[] args) {
        //Testing Default Constructor
        MyMainEmployee o1=new MyMainEmployee();
        System.out.println(o1.getName());
        System.out.println(o1.getID());

        //Modifying values via setters
        o1.setName("Jay");
        o1.setID(31);
        System.out.println(o1.getName());
        System.out.println(o1.getID());

        //Testing Single-Argument Constructor
        MyMainEmployee o2=new MyMainEmployee("Mantasha Khan");
        System.out.println(o2.getName());
        System.out.println(o2.getID());

        //Testing Two-Argument Constructor
        MyMainEmployee o3 = new MyMainEmployee("Meera", 2); 
        System.out.println(o3.getName());
        System.out.println(o3.getID());
        
    }
}
