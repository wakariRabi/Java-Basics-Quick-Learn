package base;

public class _6_变量 {

    //类变量,从属这个类，随着类一起消失。
    static double salary = 2500;

    //实例变量:从属于对象。要创建才能用。
    //布尔值默认false
    //除了基本数据类型，其余的默认为null。int默认值为0
    String name;
    int age;

    public static void main(String[] args) {
        //局部变量
        int i =10;
        System.out.println(i);

        //变量类型 变量名字  = new base._6_变量();
        _6_变量 demo = new _6_变量();
        System.out.println(demo.age);
        System.out.println(demo.name);


        //类变量
        System.out.println(salary);
    }


    //其他方法
    public void add(){


    }

/* 变量命名规范
所有变量、方法、类名：见名知意
类成员变量：首字母小写和驼峰原则：monthSalary
局部变量：首字母小写和驼峰原则
常量：大写字母和下划线：MAX_VALUE
类名：首字母大写和驼峰原则：Man，GoodMan
方法名：首字母小写和驼峰原则：run()，runRun()
 */

}
