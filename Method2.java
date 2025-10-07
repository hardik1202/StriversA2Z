package String;
import java.util.*;
public class Method2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "Hello Kalpesh";
        // true or false
        System.out.println(str.contains("pesh"));
        System.out.println(str.startsWith("Hello"));
        System.out.println(str.endsWith("esh"));

        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());

        String s1 = "I am ";
        String s2 = "Kalpesh";
        System.out.println(s1.concat(s2));
    }
}
