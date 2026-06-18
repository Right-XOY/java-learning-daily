package tts.chapter02;

/**
 * 该程序将给出用户输入金额的最少纸币+硬币组合：
 * 纸币面额：50、20、10、5、1元
 * 硬币面额：5角、1角（各最多2枚）
 * @author 屠天晟
 */
public class Change {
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
    /**
     * 1元面额
     */
    public static final int ONE_YUAN = 1;
    /**
     * 5角面额
     */
    public static final int FIVE_JIAO = 5;
    /**
     * 1角面额
     */
    public static final int ONE_JIAO = 1;
    /**
     * 角面额限制
     */
    public static final int MAX_FIVE_JIAO = 2;
    public static final int MAX_ONE_JIAO = 2;

    void main() {
        // 输入：37  或者  37.
        String input = IO.readln("请输入金额：");

        // ==============================
        // 循环找小数点（只用 charAt）
        // ==============================
        int dotIndex = -1;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '.') {
                dotIndex = i;
                break;
            }
        }

        // ==============================
        // 提取元，角固定为 0
        // ==============================
        int yuan;
        if (dotIndex != -1) {
            // 有小数点：取小数点前面
            yuan = Integer.parseInt(input.substring(0, dotIndex));
        } else {
            // 没有小数点：直接整个转数字
            yuan = Integer.parseInt(input);
        }
        int jiao = 0; // 角永远是0

        // 转换为总角数
        int amount = yuan * 10 + jiao;

        // 元部分、角部分
        int yuanAmount = amount / 10;
        int jiaoAmount = amount % 10;

        // 计算纸币
        int fifty = yuanAmount / FIFTY_YUAN;
        yuanAmount %= FIFTY_YUAN;
        int twenty = yuanAmount / TWENTY_YUAN;
        yuanAmount %= TWENTY_YUAN;
        int ten = yuanAmount / TEN_YUAN;
        yuanAmount %= TEN_YUAN;
        int five = yuanAmount / FIVE_YUAN;
        yuanAmount %= FIVE_YUAN;
        int one = yuanAmount;

        // 计算硬币
        int fiveJiao = Math.min(jiaoAmount / FIVE_JIAO, MAX_FIVE_JIAO);
        jiaoAmount -= fiveJiao * FIVE_JIAO;
        int oneJiao = Math.min(jiaoAmount / ONE_JIAO, MAX_ONE_JIAO);

        // 输出
        IO.println(yuan + "元" + jiao + "角的最少组合为：");
        IO.println(fifty + "张50元");
        IO.println(twenty + "张20元");
        IO.println(ten + "张10元");
        IO.println(five + "张5元");
        IO.println(one + "张1元");
        IO.println(fiveJiao + "枚5角");
        IO.println(oneJiao + "枚1角");
    }
}