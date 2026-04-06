package scanner;

public class _19_java方法2重载 {
    public static void main(String[] args) {
        System.out.println(max(10.0,20.0));

        System.out.println(max(10,20));
    }
    //方法可以有无限多个重名的，但是参数一定要有不同。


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


    //比大小、static是类的方法的意思。
    public static double max(double num1,double num2){
        double result =1;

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
