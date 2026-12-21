package Operators;

class Animal {}

class Dog extends Animal {}

public class InstanceofDemo {
    public static void main(String[] args) {
        Dog myDog = new Dog();

        System.out.println(myDog instanceof Dog);    // true (exact class)
        System.out.println(myDog instanceof Animal); // true (parent class)
        System.out.println(myDog instanceof Object); // true (all Java classes inherit from Object)
    }
}
