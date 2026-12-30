package Week5;

class Ammamma{

}
class Amma extends Ammamma{

}
class Son extends Amma{

}

public class instanceofExample {
    public static void main(String[] args) {
        Son obj = new Son();
        System.out.println(obj instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);

        Ammamma obj1 = new Amma();

        System.out.println();

        System.out.println(obj1 instanceof Son);
        System.out.println(obj1 instanceof Ammamma);
        System.out.println(obj1 instanceof Amma);

        Ammamma obj2 = new Ammamma();

        System.out.println(obj2 instanceof Son);
        System.out.println(obj2 instanceof Ammamma);
        System.out.println(obj2 instanceof Amma);

        Ammamma obj3 = new Son();

        System.out.println(obj3 instanceof Son);
        System.out.println(obj3 instanceof Ammamma);
        System.out.println(obj3 instanceof Amma);

    }
}