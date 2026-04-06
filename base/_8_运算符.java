package base;

public class _8_运算符 {
    public static void main(String[] args) {
        // ===================== 1. 算术运算符 =====================
        // 作用：做数学计算
        int a = 10;
        int b = 3;
        System.out.println("===== 算术运算符 =====");
        System.out.println("a + b = " + (a + b));  // 加法：13
        System.out.println("a - b = " + (a - b));  // 减法：7
        System.out.println("a * b = " + (a * b));  // 乘法：30
        System.out.println("a / b = " + (a / b));  // 除法（整数取整）：3
        System.out.println("a % b = " + (a % b));  // 取模（求余数）：1
        System.out.println("a++ = " + (a++));      // 后自增：先使用a的值(10)，再a+1 → a最终=11
        System.out.println("++a = " + (++a));      // 前自增：先a+1(12)，再使用值
        System.out.println("b-- = " + (b--));      // 后自减：先使用b的值(3)，再b-1 → b最终=2
        System.out.println("--b = " + (--b));      // 前自减：先b-1(1)，再使用值
        System.out.println();

        // ===================== 2. 赋值运算符 =====================
        // 作用：给变量赋值，简化运算
        int num = 5;  // 基础赋值
        System.out.println("===== 赋值运算符 =====");
        num += 3;     // 等价于 num = num + 3 → 8
        System.out.println("num += 3 → " + num);
        num -= 2;     // 等价于 num = num - 2 → 6
        System.out.println("num -= 2 → " + num);
        num *= 2;     // 等价于 num = num * 2 → 12
        System.out.println("num *= 2 → " + num);
        num /= 3;     // 等价于 num = num / 3 → 4
        System.out.println("num /= 3 → " + num);
        num %= 3;     // 等价于 num = num % 3 → 1
        System.out.println("num %= 3 → " + num);
        System.out.println();

        // ===================== 3. 关系运算符 =====================
        // 作用：比较两个值，结果一定是 boolean（true/false）
        int x = 8;
        int y = 5;
        System.out.println("===== 关系运算符 =====");
        System.out.println("x == y → " + (x == y));  // 等于：false
        System.out.println("x != y → " + (x != y));  // 不等于：true
        System.out.println("x > y → " + (x > y));    // 大于：true
        System.out.println("x < y → " + (x < y));    // 小于：false
        System.out.println("x >= y → " + (x >= y));  // 大于等于：true
        System.out.println("x <= y → " + (x <= y));  // 小于等于：false
        System.out.println();

        // ===================== 4. 逻辑运算符 =====================
        // 作用：连接多个 boolean 表达式，结果为 boolean
        boolean p = true;
        boolean q = false;
        System.out.println("===== 逻辑运算符 =====");
        System.out.println("p && q → " + (p && q));  // 逻辑与：全真为真，一假即假（短路）→ false
        System.out.println("p || q → " + (p || q));  // 逻辑或：一真即真，全假为假（短路）→ true
        System.out.println("!p → " + (!p));          // 逻辑非：取反 → false
        System.out.println("p & q → " + (p & q));    // 非短路与：不短路，全部执行 → false
        System.out.println("p | q → " + (p | q));    // 非短路或：不短路，全部执行 → true
        System.out.println();

        // ===================== 5. 位运算符 =====================
        // 作用：对整数的二进制位操作
        int m = 6;   // 二进制：0110
        int n = 2;   // 二进制：0010
        System.out.println("===== 位运算符 =====");
        System.out.println("m & n → " + (m & n));  // 按位与：同位都为1才是1 → 0010 → 2
        System.out.println("m | n → " + (m | n));  // 按位或：同位有1就是1 → 0110 → 6
        System.out.println("m ^ n → " + (m ^ n));  // 按位异或：同位不同为1 → 0100 → 4
        System.out.println("~m → " + (~m));        // 按位取反：所有位取反 → -7
        System.out.println();

        // ===================== 6. 移位运算符 =====================
        // 作用：对二进制位进行移位操作
        int k = 8;  // 二进制：1000
        System.out.println("===== 移位运算符 =====");
        System.out.println("k << 1 → " + (k << 1));  // 左移1位：等价×2 → 16（10000）
        System.out.println("k >> 1 → " + (k >> 1));  // 右移1位：等价÷2 → 4（0100）
        System.out.println("-8 >>> 1 → " + (-8 >>> 1));// 无符号右移：高位补0 → 2147483644
        System.out.println();

        // ===================== 7. 三元运算符 =====================
        // 格式：布尔表达式 ? 表达式1 : 表达式2
        // 规则：条件为true，执行表达式1；为false，执行表达式2
        System.out.println("===== 三元运算符 =====");
        int score = 85;
        // 判断成绩是否≥60，是则输出"及格"，否则输出"不及格"
        String result = score >= 60 ? "及格" : "不及格";
        System.out.println("成绩85分：" + result);  // 输出：及格

        int max = a > b ? a : b;  // 求a和b的最大值
        System.out.println("a和b的最大值：" + max);
        System.out.println();

        // ===================== 8. instanceof 运算符 =====================
        // 作用：判断对象是否是某个类/接口的实例，结果为boolean
        System.out.println("===== instanceof 运算符 =====");
        String str = "Java";
        boolean isString = str instanceof String;
        System.out.println("str是String类型？" + isString);  // true

        Object obj = new Object();
        boolean isObject = obj instanceof Object;
        System.out.println("obj是Object类型？" + isObject);  // true
    }
}
