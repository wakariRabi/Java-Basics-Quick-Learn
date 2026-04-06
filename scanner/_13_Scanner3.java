package scanner;
import java.util.Scanner;


public class _13_Scanner3 {
    public static void main(String[] args) {

        //创建一个扫描器对象,用于接收键盘数据。
        Scanner scanner  = new Scanner(System.in);

        System.out.println("请输入内容：");
        String str = scanner.nextLine();
        System.out.println("输入的内容为："+str);

    }
}
