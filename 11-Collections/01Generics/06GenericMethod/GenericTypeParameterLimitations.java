public class GenericTypeParameterLimitations {
    public static void main(String[] args) {
        
    }
}

class Box<T>{
    T value;

    public void printDouble()
    {
        //doubleValue() works for all classes extending Number
        //System.out.println(value.doubleValue());//The method doubleValue() is undefined for the type T ......jbtk iska(Box ka) object created hi nhi h tbtk java ko value ka type hi nhi pta h, toh ispar konsa method defined h ya nhi wo nhi pta
        //so compile time error ayega jbtk object nhi banaoge

        //abhi aap sirf wo methods call kr skte ho bina object banaye jo Object class ke andr defined hote hain
        System.out.println(value.toString());
        System.out.println(value.hashCode());
    }
}
