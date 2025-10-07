package String;
import java.util.*;
public class Method4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // substring   Str = "abcd"
        // continuous part of a string
        // a ab abc abcd b bc bcd c cd d
        String str = "abcd";
        System.out.println(str.substring(0,4)); // (included,excluded)
        System.out.println(str.substring(2));

        String s = "Physics";
        for(int j =2;j<4;j++){
            System.out.print(s.substring(j)); //ysicssics
        }
    }
}
