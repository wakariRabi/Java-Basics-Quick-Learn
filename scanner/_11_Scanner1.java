package scanner;
import java.util.Scanner;//要导包才能用

    /*
    next：
    1、一定要读取到有效字符后才可以结束输入。
    2、对输入有效字符之前遇到的空白，next0方法会自动将其去掉。
    3、只有输入有效字符后才将其后面输入的空白作为分隔符或者结束符。
    4、next()不能得到带有空格的字符串。
    */

public class _11_Scanner1 {
    public static void main(String[] args) {
        //scnner获取用户的输入

        //创建一个扫描器对象,用于接收键盘数据。
        Scanner scanner  = new Scanner(System.in);

        System.out.println("使用next方式接受：");

        //判断用户有没有输入字符串
        if(scanner.hasNext()){
            //使用next方式接收
            String str = scanner.next();
            System.out.println("输入的内容为："+str);
        }

        //凡是属于I0流的类如果不关闭会一直占用资源，要养成好习惯用完就关掉
        scanner.close();
    }
}
