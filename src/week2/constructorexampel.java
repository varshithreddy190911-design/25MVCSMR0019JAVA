package week2;

class baby{
    String name;

    baby(String name){
        this.name= name;
    }
}

public class constructorexampel {
    public static void main(String[] args) {

        baby obj = new baby("varshith");

        System.out.println(obj.name);


    }
}
/*
constructor
it is a special type of method (but not a method)
no return type
name should be same as class name
it is used to intialize an object
it is called when an object is created
 */