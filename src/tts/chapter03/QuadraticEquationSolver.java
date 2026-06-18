package tts.chapter03;

/**
 * 本程序用于求解一元二次方程的根
 * @author tts
 */

public class QuadraticEquationSolver {
    void main() {
        // 根
        double root;
        // 系数a
        int a;
        // 系数b
        int b;
        // 系数c
        int c;
        // 判别式Δ
        int delta;

        // 1.按顺序读取3个整数系数
        String numString = IO.readln("请按顺序输入一元二次方程的三个整数系数：");
        a = numString.charAt(0) - '0';
        b = numString.charAt(1) - '0';
        c = numString.charAt(2) - '0';

        // 2.特殊情况求解
        if (a == 0) {
            if (b == 0) {
                if (c != 0) {
                    IO.println("无根");
                } else {
                    IO.println("任何复数均是根");
                }
                System.exit(0);
            } else {
                root = (double) -c / b;
                IO.println("x = " + root);
            }
            System.exit(0);
        } else if (b == 0) {
            if (-c / a >= 0) {
                root = Math.sqrt((double) -c / a);
                IO.println("x1 = " + root + "，x2 = " + -root);
            } else {
                root = -Math.sqrt((double) -c / a);
                IO.println("x1 = " + root + "i，x2 = " + -root + "i");
            }
            System.exit(0);
        }

        // 3.非特殊情况求解（用求根公式）
        delta = b * b - 4 * a * c;
        if (delta > 0) {
            double sqrtDelta = Math.sqrt(delta);
            double root1 = (-b + sqrtDelta) / (2 * a);
            double root2 = (-b - sqrtDelta) / (2 * a);
            IO.println("x1 = " + root1 + "，x2 = " + root2);
        } else  if (delta == 0) {
            root = - (double) b / (2 * a);
            IO.println("x1 = x2 = " + root);
        } else {
            // 实部
            double realPart = -(double) b / (2 * a);
            // 虚部
            double imPart = Math.sqrt(-delta) / (2 * a);
            IO.println("x1 = " + realPart + "+" + imPart + "i，x2 = " + realPart + -imPart + "i");
        }

    }
}
