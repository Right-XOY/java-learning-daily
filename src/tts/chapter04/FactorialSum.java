package tts.chapter04;

/***
 * 该程序用于计算阶乘
 * @author tts
 */

public class FactorialSum {
    void main() {
        String nStr = IO.readln("请输入正整数 n：");
        int n = Integer.parseInt(nStr);
        // 定义变量 sum 存储阶乘的和
        int sum = 0;
        // 定义变量 fact 存储当前项的阶乘值
        int fact = 1;
        // 循环计算 1! 到 n! 的阶乘，并累加求和
        for (int i = 1; i <= n; i++) {
            fact *= i;
            sum += fact;
        }
        // 根据 n 的不同值，分格式输出结果
        if (n > 2) {
            IO.println("1!+2!+...+" + n + "! = " + sum);
        } else if (n == 2) {
            IO.println("1!+2! = " + sum);
        } else {
            IO.println("1! = " + sum);
        }
    }
}