package Weak4;

class Employee {
    int eid;
    String ename;

    public int getEid() {
        return eid;
    }


    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Employee(int eid, String ename) {
        this.eid = eid;
        this.ename = ename;
    }
}




public class EncapsulationEx2 {
    public static void main(String[] args) {

        Employee obj = new Employee(269,"pranav");
        obj.setEname("Pranav Teja");

        System.out.println(obj.getEname());
        System.out.println(obj.getEid());


    }
}
