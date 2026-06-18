package tts.chapter04;

/***
 * 该程序用于根据输入的行数生成倒三角星号图像
 * @author tts
 */

public class StarPrinter {
    void main() {
        // 获取用户输入的行数n
        String nStr = IO.readln("请输入一个正整数n：");
        int n = Integer.parseInt(nStr);
        // 外循环控制行数
        for (int i = 1; i <= n; i++) {
            int starCount = 2*(n - i + 1) - 1;
            // 内循环1打印空格，实现居中效果
            for (int j = 1; j <= i - 1; j++) {
                IO.print(" ");
            }
            // 内循环2打印各行星号排列
            for (int k = 1; k <= starCount; k++) {
                IO.print("*");
            }
            // 换行
            IO.println();
        }
    }
}