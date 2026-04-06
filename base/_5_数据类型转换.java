package base;

public class _5_数据类型转换 {
    public static void main(String[] args) {
         //运算的时候，不同数据类型会先转换为同一数据类型,然后进行运算。
        //byte、short、char -> int -> long -> float -> double

        int i = 128;
        byte b = (byte)i; //内存溢出
        double c = i;
        // 强制转换 （类型）变量类型  高 --> 低
        // 自动转换  低 ---> 高
        System.out.println(i);
        System.out.println(b);

       /*注意点
       1.不能对布尔值进行转换
       2.不能把对象类型转换为不相干的类型。
       3.在把高容量转换为低容量的时候，强制转换
       4.转换的时候存在内存溢出,或者精度问题
        */

        System.out.println((int)23.7); //23
        System.out.println((int)-45.89f); //-45


        //经典错误
        int num1 = 10_0000_0000;
        int num2 = 20;
        long total = num1 * num2;//在转换为long类型之前，就已经发生了错误。
        System.out.println(total);
        long total1 = num1 * ((long)num2);
        System.out.println(total1);
    }
}
