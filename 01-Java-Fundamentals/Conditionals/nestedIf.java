package Conditionals;

public class nestedIf {
    public static void main(String[] args) {

        int age = 21;
        boolean hasLicense = true;

        if (age >= 18) {
            System.out.println("You are eligible by age.");

            if (hasLicense) {
                System.out.println("You can drive.");
            }
            else {
                System.out.println("You need a driving license.");
            }
        }
        else {
            System.out.println("You are underage.");
        }
    }
}