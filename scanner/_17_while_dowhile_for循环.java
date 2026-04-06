package scanner;

public class _17_while_dowhile_for循环 {
    public static void main(String[] args) {
        int i = 20;
        while(i>0){
            System.out.println(i);
            i--;
        }
        System.out.println("---------------------------------------");
        int j = 1;
        do{
            System.out.println(j);
            j++;
        }while (j<=20);
        System.out.println("---------------------------------------");
        //for循环和C语言一样，不浪费时间了。
        //for循环语句是支持迭代的一种通用结构，是最有效、最灵活的循环结构。
        //增强for循环
        int[] numbers = {10,20,30,40,50};
        //遍历数组元素
        for(int x:numbers){
            System.out.println(x);
        }

        //break在任何循环语句的主体部分，均可用break控制循环的流程。break用于强行退出循环，
        //不执行循环中剩余的语句。（break语句也在switch语句中使用）
        //continue语句用在循环语句体中，用于终止某次循环过程，即跳过循环体中尚未执行的语句，
        //接着进行下一次是否执行循环的判定。
        //goto、label
    }
}
