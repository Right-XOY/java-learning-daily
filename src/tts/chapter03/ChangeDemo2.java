package tts.chapter03;

/**
 * 该程序将给出用户输入金额的最少纸币组合：
 * 其中纸币面额分别为：50、20、10、5、1
 * @author tts
 */
public class ChangeDemo2 {
    /**
     * 50元面额
     */
    public static final int FIFTY_YUAN = 50;
    /**
     * 20元面额
     */
    public static final int TWENTY_YUAN = 20;
    /**
     * 10元面额
     */
    public static final int TEN_YUAN = 10;
    /**
     * 5元面额
     */
    public static final int FIVE_YUAN = 5;
    void main() {
        //用于存储用户输入的金额
        int amount, OriginalAmount;
        //用于存储不同面额纸币的张数
        int fifty, twenty, ten, five, one;
        IO.println();
        // 1.获取amount的值
        String amount_string;
        amount_string = IO.readln("请输入金额（1到100之间的整数）：");
        amount = Integer.parseInt(amount_string);

        // 验证amount的值合法性
        if (amount > 100 || amount <= 1) {
            IO.println("输入金额超出范围！");
            System.exit(0);
        }

        // 2. 将amount的值拷贝一份
        OriginalAmount = amount;
        // 3. 计算纸币的组合
        fifty = amount / FIFTY_YUAN;
        //amount = amount - fifty * 50;//等价于 amout -= fifty * 50;
        //等价于 amount = amount % 50; 等价于 amount %= 50;
        amount %= FIFTY_YUAN;
        twenty = amount / TWENTY_YUAN;
        amount %= TWENTY_YUAN;
        ten = amount / TEN_YUAN;
        amount %= TEN_YUAN;
        five = amount / FIVE_YUAN;
        amount %= FIVE_YUAN;
        one = amount;

        // 4. 输出结果，同时隐藏张数为0的纸币张数数据
        IO.println(OriginalAmount + "元等于下面纸币的组合：");
        if (fifty > 0) {
            IO.println(fifty + "张50元");
        }
        if (twenty > 0) {
            IO.println(twenty + "张20元");
        }
        if (ten > 0) {
            IO.println(ten + "张10元");
        }
        if (five > 0) {
            IO.println(five + "张5元");
        }
        if (one >0) {
            IO.println(one + "张1元");
        }
    }
}
