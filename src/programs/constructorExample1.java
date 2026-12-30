package programs;

class student {

    String name;
    int id;

    student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    student(String name) {
        System.out.println(name);
    }
}


public class constructorExample1 {
    public static void main(String[] args) {

        student obj = new student("pranav");
        student obj1 = new student("teja");

    }
}
