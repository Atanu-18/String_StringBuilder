import java.util.Arrays;

public class methods {
    public static void main(String[] args) {
        String name = "Atanu Mandal";

        System.out.println(name.toCharArray());
        System.out.println(Arrays.toString(name.toCharArray()));

        System.out.println(name.toLowerCase());

        System.out.println(name.indexOf('d'));


        System.out.println("    Atanu    ".strip()); //extra space remove

        System.out.println(Arrays.toString(name.split(" ")));
    }
}
