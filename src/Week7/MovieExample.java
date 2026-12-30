package Week7;

abstract class Ranbir {
    abstract void outfit();
}

class NagaChaitanya extends Ranbir {

    @Override
    void outfit() {
        System.out.println("i know outfit");
    }
}

public class MovieExample {
    public static void main(String[] args) {
        Ranbir obj = new NagaChaitanya();
        obj.outfit();

    }
}
