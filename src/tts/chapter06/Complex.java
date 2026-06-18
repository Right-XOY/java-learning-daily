package tts.chapter06;

public class Complex {
    private int real;
    private int imaginary;

    /**
     * 创建实部为theReal，虚部为theImaginary的复数
     * @param theReal 实部
     * @param theImaginary 虚部
     */
    public Complex(int theReal, int theImaginary) {
        real = theReal;
        imaginary = theImaginary;
    }

    /**
     * 复数0
     */
    public static final Complex ZERO = new Complex(0, 0);

    /**
     * 复数1
     */
    public static final Complex ONE = new Complex(1, 0);

    /**
     * 复数i
     */
    public static final Complex I = new Complex(0, 1);

    /**
     * 只含有实部的复数（静态工厂）
     * @param real 实部
     * @return 新的纯实数复数
     */
    public static Complex real(int real) {
        return new Complex(real, 0);
    }

    /**
     * 只含有虚部的复数（静态工厂）
     * @param imaginary 虚部
     * @return 新的纯虚数复数
     */
    public static Complex imaginary(int imaginary) {
        return new Complex(0, imaginary);
    }

    /**
     * 复数加法
     * @param other 与之相加的复数
     * @return 相加后的结果
     */
    public Complex add(Complex other) {
        Complex result;
        result = new Complex(real+other.real, imaginary+other.imaginary);
        return result;
    }

    /**
     * 复数减法
     * @param other 与之相减的的复数
     * @return 相减后的结果
     */
    public Complex sub(Complex other) {
        Complex result;
        if (this == other) {
            result = ZERO;
            return result;
        } else if (other == ZERO) {
            result = this;
            return result;
        } else {
            result = new Complex(real - other.real, imaginary - other.imaginary);
            return result;
        }
    }

    /**
     * 复数乘法
     * @param other 与之相乘的复数
     * @return 相乘后的结果
     */
    public Complex mul(Complex other) {
        Complex result;
        result = new Complex(real * other.real - imaginary * other.imaginary,
                real * other.imaginary + imaginary * other.real);
        return result;
    }

    /**
     * 复数的非负n次方
     * @param n 幂次
     * @return 原复数的n次方
     */
    public Complex power(int n) {
        Complex result = new Complex(1, 0);
        Complex base = this;
        for (int k = 1; k <= n; k++) {
            int newReal = result.real * base.real - result.imaginary * base.imaginary;
            int newImag = result.real * base.imaginary + result.imaginary * base.real;
            result = new Complex(newReal, newImag);
        }
        return result;
    }

    /**
     * 将当前复数与传入的复数数组中所有复数相加
     * @param others 要相加的复数数组
     * @return 所有复数之和的结果
     */
    public Complex add(Complex[] others) {
        Complex sum = this;
        for (Complex c : others) {
            sum = sum.add(c);
        }
        return sum;
    }

    /**
     * 将当前复数与传入的复数数组中所有复数连乘
     * @param others 要连乘的复数
     * @return 所有复数连乘的结果
     */
    public static Complex mulAll(Complex[] others) {
        Complex product = ONE;
        for (Complex c : others) {
            product = product.mul(c);
        }
        return product;
    }

    /**
     * 获取模长
     * @return 模长
     */
    public double getMod() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    /**
     * 判断是否是纯虚数
     */
    public boolean isImaginary() {
        return real == 0 && imaginary != 0;
    }

    /**
     * 判断是否是实数
     */
    public boolean isReal() {
        return imaginary == 0;
    }

    /**
     * 输出
     */
    public void writeOutput() {
        System.out.println(this);
    }

    /**
     * 判断两个复数是否相等
     */
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Complex other = (Complex) obj;
        return real == other.real && imaginary == other.imaginary;
    }

    /**
     * 辅助方法转为字符串
     * @return 可打印的字符串
     */
    public String toString() {
        if (imaginary == 0) {
            return real + "";
        }
        if (real == 0) {
            if (this == I) return "i";
            if (imaginary == -1) return "-i";
            return imaginary + "i";
        }
        if (imaginary == 1) {
            return real + "+i";
        }
        if (imaginary == -1) {
            return real + "-i";
        }
        if (imaginary > 0) {
            return real + "+" + imaginary + "i";
        } else {
            return real + "-" + (-imaginary) + "i";
        }
    }

    /**
     * 实部访问器
     * @return 返回实部
     */
    public int getReal() {
        return real;
    }

    /**
     * 虚部访问器
     * @return 返回虚部
     */
    public int getImaginary() {
        return imaginary;
    }
}