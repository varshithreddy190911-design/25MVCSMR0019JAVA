package week3.stringtut;


public class StringEx {

    public static void main(String[] args) {

        String s =new String("kumar");

        String a = new String("kumar");
        System.out.println(s == a);
        System.out.println(s.equals(a));


    }
}

/*
string is immutable ,  it create new object
2 ways to create object

1) string literal
2) new keyword
 == checks address reference
 .equals checks content value
 */