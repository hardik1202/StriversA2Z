package String;
import java.util.*;
public class Method1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "Hello World";
//        System.out.println(str.length());
//        System.out.println(str.charAt(0));
//        System.out.println(str.indexOf('l'));

        /*  str.compareTo(gtr)
        str = gtr -> 0
        str > gtr -> +ve   lexographically     +VE (H I J K) 4
        str < gtr -> -ve
         */

        String gtr = "Hello X";
        System.out.println(str.compareTo(gtr));
        System.out.println(gtr.compareTo(str));

    }
}
// in array :- length
// in string :- length()