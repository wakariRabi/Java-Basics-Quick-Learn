package scanner;

import java.util.Scanner;

public class _15_if选择结构 {
    public static void main(String[] args) {
        //JAVA的基本结构就是顺序结构，除非特别指明，否则就按照顺序一句一句执行。
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入内容");
        String s = scanner.nextLine();
        //equals：判断字符串是否相等
        if(s.equals("Hello")){
            System.out.println(s);

        } else if (s.equals("W")) {
            System.out.println(s);
        } else {
            System.out.println("不是Hello也不是W");
        }
        System.out.println("End!");
        scanner.close();
    }
}
