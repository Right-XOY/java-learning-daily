package tts.chapter04;

/***
 * 该程序用于计算[0,+∞]范围内数a的开方
 * @author tts
 */

public class SqrtCalculator {
    void main() {
        String aStr = IO.readln("输入一个正数a：");
        double a = Double.parseDouble(aStr);

        // 判断是否为负数
        if (a < 0) {
            IO.println("负数不能开平方！");
            System.exit(0);
        }
        if (a == 0) {
            IO.println("迭代次数 n = 0");
            IO.println("近似值 xn = 0.0");
            IO.println("Math.sqrt(a) = 0.0");
            IO.println("前8位是否相同：true");
            System.exit(0);
        }
        double xn = 0.0; // x0 = 0
        int n = 0; // 迭代次数
        final double eps = 1e-9; // 误差要求
        double scale = 1.0; // 缩放因子
        // a>1 处理
        double tempA = a;
        while (tempA > 1) {
            tempA = tempA / 4;
            scale = scale * 2;
        }
        while (true) {
            // 计算下一项 x_{n+1}
            double xn1 = xn + (tempA - xn * xn) / 2.0;
            double step = xn1 - xn;
            if (tempA > 0 && (2.0 / tempA) * step < eps) {
                xn = xn1;
                break;
            }

            xn = xn1;
            n++;
        }
        xn = xn * scale;

        // 输出结果
        IO.println("迭代次数 n = " + n);
        IO.println("近似值 xn = " + xn);

        // 用 Math.sqrt 对比
        double trueVal = Math.sqrt(a);
        IO.println("Math.sqrt(a) = " + trueVal);

        // 比较前8位
        String approxStr = String.format("%.10f", xn);
        String trueStr = String.format("%.10f", trueVal);
        boolean match = approxStr.substring(0, 9).equals(trueStr.substring(0, 9));
        IO.println("前8位是否相同：" + match);
    }
}