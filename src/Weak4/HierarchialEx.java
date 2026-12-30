package Weak4;

class Father {
    void color() {
        System.out.println("white");
    }
}
 class Brother extends Father {

 }
class Sister extends Father {

}


public class HierarchialEx {
    public static void main(String[] args) {
        Brother obj1 = new Brother();
        Sister obj2 = new Sister();
        obj1.color();
    }
}
