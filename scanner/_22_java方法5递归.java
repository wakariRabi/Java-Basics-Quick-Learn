package scanner;
//利用递归可以用简单的程序来解决一些复杂的问题。它通常把一个大型复杂的问题层层转化为
//一个与原问题相似的规模较小的问题来求解，递归策略只需少量的程序就可描述出解题过程所
//需要的多次重复计算，大大地减少了程序的代码量。递归的能力在于用有限的语句来定义对象
//的无限集合。

//递归结构包括两个部分：
//递归头：什么时候不调用自身方法。如果没有头，将陷入死循环。
//递归体：什么时候需要调用自身方法。

public class _22_java方法5递归 {
    public static void main(String[] args) {
        _22_java方法5递归 DEMO = new _22_java方法5递归();
        //DEMO.test();

        System.out.println(f(4));
    }


    public void test(){
        test();
    }


    public static  int f(int n){
        if (n==1){
            return 1;
        }else {
            return  n*f(n-1);
        }
    }
}
