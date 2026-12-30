package Weak4;

class GrandMother {
    void chubby() {
        System.out.println("chubby");
    }
}

class Mother extends GrandMother {


}

class Son extends Mother {

    void chubby() {
        System.out.println(" more chubby");
    }

}


public class FamilyEx {
    public static void main(String[] args) {
        Son obj = new Son();
        obj.chubby();

    }
}
