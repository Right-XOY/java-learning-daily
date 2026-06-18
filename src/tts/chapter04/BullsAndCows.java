package tts.chapter04;

/***
 * 本程序用于玩猜数字游戏
 * @author tts
 */

public class BullsAndCows {
    /***
     * 玩家猜数字的次数
     */
    public static final int HARD = 5;
    void main() {
        // 电脑随机生成的整数
        int result;
        // 玩家输入的整数
        int number = 0;
        // 标记游戏输赢
        boolean isWin = false;
        IO.println("猜数字游戏开始！");
        IO.println("电脑已经生成1到99内的一个整数......");
        // 1. 电脑随机生成一个整数（1-99）
        result = (int) (Math.random() * 99)+1;

        // 2. 玩家猜数字
        for (int i = 0; (i < HARD) && (!isWin); i++) {
            // 获取玩家输入的整数
            String numberStr = IO.readln("请输入你要猜的数字是：");
            number = Integer.parseInt(numberStr);
            // 比较大小：number 与 result
            if (number > result) {
                IO.println("你输入的数字太大了！");
            } else if (number < result) {
                IO.println("你输入的数字太小了！");
            } else {
                // number == result
                isWin = true;
                // 推出循环
            }
        }
        // 3. 显示结果
        IO.println(isWin ? "你赢了！": "你输了!");
        IO.println("电脑出的数字是：" + result);
        IO.println("你最好猜的数字是" + number);
    }
}
