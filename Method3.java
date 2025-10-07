package String;
import java.util.*;
public class Method3 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String str = "Kalpesh";
      str += " Gausvami";
      str += ' ';
      str += 10;
      System.out.println(str);
      String gtr = "Kalpesh";
      System.out.println(gtr + " Gausvami" + ' ' + 10);

      // abc1020 or abc30  // left to right
        System.out.println("abc"+10+20);    // abc1020
        System.out.println(10+20+"abc");    // 30abc
        System.out.println("abc"+(10+20));  // abc30

    }
}
