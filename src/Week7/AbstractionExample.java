package Week7;

abstract class santhosh {
    abstract void helicoptershot();
}

class Dhoni extends santhosh {

    @Override
    void helicoptershot() {
        System.out.println("i know helicoptershot");
    }
}
public class AbstractionExample {
    public static void main(String[] args) {
    santhosh obj = new Dhoni();
    obj.helicoptershot();

    }
}

/*
Abstraction - 2 types

abstraction class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implement it
 */