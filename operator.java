import java.util.ArrayList;

class operator{
    public static void main(String[] args) {
        System.out.println('a' + 'b'); //char
        System.out.println("a" + "b"); //string
        System.out.println('a' + 3);  //char + int
        System.out.println((char)('a' + 3));

        // only + operator

        //concatenation
        System.out.println("a" + 3);  //string + int
        //same after few steps "a"+"1"
        // integer will be converted to Integer that will call toString


        System.out.println("Ram" + new ArrayList<>());
        System.out.println("Ram" + new Integer(56));


        // error
        System.out.println(new Integer(56) + "" + new ArrayList<>());



        System.out.println("a" + 'b'); //string + char



    }
}