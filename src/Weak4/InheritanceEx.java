package Weak4;

class PranavDad {
    int Height() {
        return 6;
    }
}

class Pranav extends PranavDad {

    int Height() {
        return 511;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {

        Pranav obj = new Pranav();
        System.out.println(obj.Height());


    }
}







/*
Inheritance
acuquring properties & methods from 1 class to another class


total 5

Single
Multi level
Hierarchial

java doesnt support multiple & hybrid

 */