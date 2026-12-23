package week2;

class student{
    int id;
    String name;
    int age;

    public student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public student(int id, String name,int age) {
        this.id = id;
        this.name = name;
        this.age=age;
    }
}
public class studentex {
    public static void main(String[] args) {
        student obj=new student(1,"varshith",20);
        System.out.println(obj.id);
        System.out.println(obj.name);
        System.out.println(obj.age);

        student obj1=new student(2,"sai",19);

    }
}

