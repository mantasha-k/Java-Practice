public class methodOverloading {
    int add(int a, int b){return a+b;} //base version

    int add(int a, int b, int c){return a+b+c;} //diff no. of parameters

    double add(double a, double b){return a+b;} //diff type of parameters--> so return type also diff

    //when type of parameters are diff--->order of parameter types is also diff
    void show(int a, String b){};
    void show(String a, int b){};

    //double add(int a, int b){return a+b;}//same parameters but only return type diff--> wrong--> compile time error
    //int add(int x, int y){return x+y;}//diff parameter names only
}

//it is compile time polymorphism


