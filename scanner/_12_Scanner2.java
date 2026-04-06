package scanner;
import java.util.Scanner;//要导包才能用


/*
    nextLineO:
    1、以Enter为结束符，也就是说nextLine()方法返回的是输入回车之前的所有字符。
    2、可以获得空白。
*/
public class _12_Scanner2 {
    public static void main(String[] args) {
        //scnner获取用户的输入

        //创建一个扫描器对象,用于接收键盘数据。
        Scanner scanner  = new Scanner(System.in);

        System.out.println("使用nextline方式接受：");

        //判断用户有没有输入字符串
        if(scanner.hasNextLine()){
            //使用next方式接收
            String str = scanner.nextLine();
            System.out.println("输入的内容为："+str);
        }

        //凡是属于I0流的类如果不关闭会一直占用资源，要养成好习惯用完就关掉
        scanner.close();
    }
}
