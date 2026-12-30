package Weak4;

class student {
    int sid;
    String name;

    public int getSid() {
        return sid;


    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }
    }
}


public class EncapsulationEx {
    public static void main(String[] args) {

        student obj = new student();
        obj.sid = -101;
        obj.name = "pranav";

        System.out.println(obj.name);
        System.out.println(obj.sid);

    }
}

/*

Encapsulation

Binding data & methods together in an single entity
(to protect data through methods)

keep variable private,
access variables through methods

 */
