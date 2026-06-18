package tts.chapter06;

public class ComplexTest {
    void main() {
        Complex base = new Complex(1,1);
        for (int i = 1; i <= 10; i++) {
            Complex result = base.power(i);
            IO.println("复数1+i的" + i + "次方是：" + result.toString());
        }

        IO.println("");
        Complex.I.writeOutput();

        Complex pureImag = new Complex(0, 5);
        pureImag.writeOutput();
        boolean isPureImag = pureImag.isImaginary();
        IO.println("是否为纯虚数：" + isPureImag);
        IO.println("");

        // 减法、乘法运算验证结果
        Complex a = new Complex(3, 2);
        Complex b = new Complex(1, 4);

        // 减法
        Complex subResult = a.sub(b);
        Complex subExpected = new Complex(2, -2);
        IO.println("减法结果：" + subResult);
        IO.println("预期结果：" + subExpected);
        IO.println("减法结果是否正确：" + subResult.equals(subExpected));
        IO.println("");

        // 乘法
        Complex mulResult = a.mul(b);
        Complex mulExpected = new Complex(-5, 14);
        IO.println("乘法结果：" + mulResult);
        IO.println("预期结果：" + mulExpected);
        IO.println("乘法结果是否正确：" + mulResult.equals(mulExpected));
        IO.println("");

        // 幂运算验证结果
        Complex base2 = new Complex(1, 1);
        Complex powerResult = base2.power(2); // (1+i)^2 = 2i
        Complex powerExpected = new Complex(0, 2);
        IO.println("(1+i)的2次方：" + powerResult);
        IO.println("预期结果：" + powerExpected);
        IO.println("幂运算结果是否正确：" + powerResult.equals(powerExpected));
        IO.println("");

        Complex[] complexArr = new Complex[10];
        for (int i = 0; i < complexArr.length; i++) {
            int real = -5 + (int) (Math.random() * 11);
            int imag = -5 + (int) (Math.random() * 11);
            complexArr[i] = new Complex(real, imag);
            IO.println("第" + (i + 1) + "个：" + complexArr[i]);
        }

        Complex sum = Complex.ZERO.add(complexArr);
        Complex product = Complex.mulAll(complexArr);

        IO.println("所有复数之和：" + sum);
        IO.println("和的模长：" + sum.getMod());
        IO.println("所有复数之积：" + product);
        IO.println("积的模长：" + product.getMod());
    }
}