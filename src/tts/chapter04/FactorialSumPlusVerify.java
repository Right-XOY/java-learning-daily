package tts.chapter04;

/**
 * 该程序验证n符合要求
 * @author tts
 */

public class FactorialSumPlusVerify {
    void main() {
        long sum = 0;
        long fact = 1;
        int n = 0;
        final int MAX = Integer.MAX_VALUE;

        // 找到刚好 >= MAX 的n
        while (sum < MAX) {
            n++;
            fact *= n;
            sum += fact;
        }

        // 输出验证结果
        IO.println("满足条件的最小 n = " + n);
        IO.println("S(" + n + ") = " + sum);
        IO.println("Integer.MAX_VALUE = " + MAX);
        IO.println("验证：S(" + (n-1) + ") = " + (sum - fact) + " < " + MAX);
    }
}