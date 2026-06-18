package tts.chapter05;

public class Vector2 {
        private int x;
        private int y;

    public void writeOutput() {
        IO.println("向量：(" + x + ", " + y + ")");
    }

    /**
     * 无参构造方法
     */
    public Vector2() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * 带参构造方法
     * @param x 向量x分量
     * @param y 向量y分量
     */
    public Vector2(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * 计算向量的模长（绝对值）
     * @return 模长
     */
    public double abs() {
        return Math.sqrt(x * x + y * y);
    }

    /**
     * 获取 x 分量的绝对值
     * @return |x|
     */
    public double getAbsOfX() {
        return Math.abs(x);
    }

    /**
     * 输出 x 分量的值
     */
    public void outputOfX() {
        System.out.println("x分量：" + x);
    }

    /**
     * 向量内积（点积）
     * @param other 另一个向量
     * @return 点积结果
     */
    public double innerProduct(Vector2 other) {
        return this.x * other.x + this.y * other.y;
    }

    /**
     * 标量乘法
     * @param s 标量
     * @return 当前向量
     */
    public Vector2 scalarMultiply(double s) {
        this.x *= s;
        this.y *= s;
        return this;
    }

    /**
     * 向量加法
     * @param other 另一个向量
     * @return 相加后的新向量
     */
    public Vector2 add(Vector2 other) {
        return new Vector2(this.x + other.x, this.y + other.y);
    }

    /**
     * 向量减法
     * @param other 另一个向量
     * @return 相减后的新向量
     */
    public Vector2 subtract(Vector2 other) {
        return new Vector2(this.x - other.x, this.y - other.y);
    }

    /**
     * 获取向量分量数组
     * @return 分量数组
     */
    public double[] getComponents() {
        return new double[]{x, y};
    }

    /**
     * 设置向量分量
     * @param x 新x
     * @param y 新y
     */
    public void setComponents(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * 判断两个向量是否相同
     * @param other 另一个向量
     * @return 相同返回true
     */
    public boolean isSame(Vector2 other) {
        return this.x == other.x && this.y == other.y;
    }

    /**
     * 判断两个向量是否线性相关
     * 公式：x1*y2 == x2*y1
     * @param other 另一个向量
     * @return 线性相关返回true
     */
    public boolean isLinearlyDependent(Vector2 other) {
        return this.x * other.y == this.y * other.x;
    }

    /**
     * 当前向量 + 数组中所有向量，结果修改在自身
     * @param list 向量数组
     * @return 当前向量
     */
    public Vector2 sum(Vector2[] list) {
        for (Vector2 v : list) {
            this.x += v.x;
            this.y += v.y;
        }
        return this;
    }
}