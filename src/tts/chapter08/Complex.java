package tts.chapter08;

/**
 * 复数类
 * 实现复数的四则运算、幂运算、数组批量运算、判断与格式输出等功能
 */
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
        return  result;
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
     * 重写toString方法，按题目要求格式返回复数的字符串表示
     * @return 符合题目格式的复数字符串
     */
    @Override
    public String toString() {
        int a = real;
        int b = imaginary;

        if (b == 0) {
            return String.valueOf(a);
        }
        if (a == 0) {
            return b + "i";
        }
        if (b > 0) {
            return a + "+" + b + "i";
        }
        else {
            return a + "-" + (-b) + "i";
        }
    }

    /**
     * 重写equals方法，按PPT模板判断两个复数是否相同
     * @param obj 要比较的对象
     * @return 若两个复数的实部和虚部都相等，则返回true；否则返回false
     */
    @Override
    public boolean equals(Object obj) {
        // 1. 自引用判断：如果是同一个对象，直接返回true
        if (this == obj) {
            return true;
        }
        // 2. null和类型判断：如果obj为null或不是Complex类型，返回false
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        // 3. 类型转换
        Complex other = (Complex) obj;
        // 4. 比较核心属性：实部和虚部是否相等
        return real == other.real && imaginary == other.imaginary;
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
