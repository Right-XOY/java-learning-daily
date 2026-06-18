package tts.chapter04;

/**
 * 该程序用于找到最小的正整数 n
 * @author tts
 */

public class FactorialSumPlus {
    void main() {
        // 定义阶乘和变量，使用long类型防止溢出
        long sum = 0;
        // 定义当前阶乘变量，使用long类型防止溢出
        long fact = 1;
        // 记录当前的n值
        int n = 0;

        // 循环：当阶乘和小于整数最大值时，继续计算
        while (sum < Integer.MAX_VALUE) {
            n++;
            fact *= n;
            sum += fact;
        }

        // 输出满足条件的最小n
        IO.println("满足条件的最小 n = " + n);
        // 输出此时的阶乘和
        IO.println("此时的和为：" + sum);
        // 输出整数最大值
        IO.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);
    }
}