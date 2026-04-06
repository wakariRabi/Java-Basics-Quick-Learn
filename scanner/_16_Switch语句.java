package scanner;

public class _16_Switch语句 {
    public static void main(String[] args) {
        //switch语句中的变量类型可以是：byte、short.、int 或者 char。
        //从Java SE 7 开始
        //switch支持字符串String类型了。字符串变成hashcode
        //同时case标签必须为字符串常量或字面量。
        //case穿透、switch 匹配一个具体的值
        //反编译 java---Class（字节码文件）----反编译（IDEA）

        //可以看根目录下的out文件夹，里面有真正的反编译的源码。
        char grade = 'C';
        switch(grade){
            case 'A':
                System.out.println(">=90");
                break;//可选
            case 'B':
                System.out.println(">=80");
                break;
            case 'C':
                System.out.println(">=70");
                break;
            case 'D':
                System.out.println(">=60");
                break;
            default:
                System.out.println("<60");
        }
    }
}
