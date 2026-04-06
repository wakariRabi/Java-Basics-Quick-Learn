package scanner;

import java.util.Scanner;

public class _14_Scanner4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ================ 1. 必须输入整数，不是就提示错误 ================
        System.out.println("===== 功能1：必须输入整数 =====");
        int num = 0; // 用来存正确的整数

        // 循环：直到输入正确整数才退出
        while (true) {
            System.out.print("请输入一个整数：");

            // 判断：控制台输入的是不是整数
            if (sc.hasNextInt()) {
                num = sc.nextInt(); // 是整数就接收
                System.out.println("你输入的整数是：" + num);
                break; // 输入正确，跳出循环
            } else {
                // 不是整数 → 打印提示
                System.out.println("错误！你输入的不是整数，请重新输入！");
                sc.next(); // 必须写！清空错误输入，否则死循环
            }
        }

        System.out.println("------------------------------");

        // ================ 2. 输入多个数字，求平均值 ================
        System.out.println("===== 功能2：输入多个数字求平均数 =====");
        System.out.print("请输入你要输入几个数字：");
        int count = sc.nextInt(); // 要输入的数字个数

        double sum = 0; // 总和（用double防止小数）

        // 循环输入 count 个数字
        for (int i = 1; i <= count; i++) {
            System.out.print("请输入第" + i + "个数字：");
            // 这里也做了判断：必须输入数字
            while (!sc.hasNextDouble()) {
                System.out.println("请输入有效数字！");
                sc.next();
            }
            double n = sc.nextDouble();
            sum += n; // 累加
        }

        // 计算平均值
        double avg = sum / count;
        System.out.println("总和：" + sum);
        System.out.println("平均值：" + avg);

        sc.close();
    }
}
