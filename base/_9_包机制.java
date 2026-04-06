package base;

public class _9_包机制 {
    public static void main(String[] args) {
        /*
        分类管理代码：把工具类、业务类、模型类分开，不乱
        防止类名重复：两个地方都叫 User.java 不会打架
        控制访问权限：有些类只能包内用，外面不能用
        工程规范化：所有 Java 项目都必须用包


        包的命名规则（全世界统一）
        全部小写 + 域名倒写比如：
        百度：com.baidu.project
        阿里：com.ali.user
        你自己：com.yourname.test


        A 包想用 B 包的类，必须 导入：
        // 导入别的包的类
        import com.xxx.utils.StringUtil;

        // 导入整个包
        import com.xxx.utils.*;

        Java 有 4 种权限，包是核心：
        public：任何地方都能用
        protected：同包 + 子类能用
        默认（不写）：只有同包能用
        private：只有自己能用

        包 = 文件夹，用来分类、防重名
        第一行写 package 定义包名
        用别的包必须 import
        权限和包强相关
         */
    }
}
