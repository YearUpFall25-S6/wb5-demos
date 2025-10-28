package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Animal a = new Animal("Ralph");

        System.out.println("The animal's name is " + a.getName());


        Dog d = new Dog("Spot", "bulldog");

        System.out.println("The dogs name is " + d.getName());

        System.out.println();

    }
}