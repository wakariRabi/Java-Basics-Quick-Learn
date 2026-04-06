package scanner;

public class _21_java方法4可变参数 {
    public static void main(String[] args) {
        //在方法声明中，在指定参数类型后加一个省略号...
        //它必须是方法的最后一个参数。任何普通的参数必须在它之前声明。

        _21_java方法4可变参数 demo = new _21_java方法4可变参数();
        demo.test(1,2,3,4,5);//test这个方法存在这个类里面，用这种方式调用方法。
    }

    public void test(int... i){
        System.out.println(i[0]);
        System.out.println(i[1]);
        System.out.println(i[2]);
        System.out.println(i[3]);
        System.out.println(i[4]);
    }
}
