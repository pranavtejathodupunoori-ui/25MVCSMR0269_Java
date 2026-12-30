package Weak4;

class Tiger {
    void eat() {
        System.out.println("simple eating");
    }
    void eat(String Chicken) {
        System.out.println(Chicken);
    }
}


public class AnimalEx {
    public static void main(String[] args) {

         Tiger obj = new Tiger();
         obj.eat();
         obj.eat("Sneha chicken");
    }
}
