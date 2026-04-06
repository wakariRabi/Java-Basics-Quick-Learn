package scanner;

public class _18_java方法1 {
    //main方法，被虚拟机调用
    public static void main(String[] args) {
        // 修饰名 返回值类型 方法名（参数类型 参数名）{xxxx return 返回值;}
        //java都是值传递。
System.out.println(max(10,20));
    }

    //比大小、static是类的方法的意思。
    public static int max(int num1,int num2){
        int result =1;

        if(num1 == num2){
            System.out.println("两个数相等了，没有最大值");
            return 0;
        }

        if(num1 > num2){
           result = num1;
        }else{
            result = num2;
        }

        return result;
    }
}
