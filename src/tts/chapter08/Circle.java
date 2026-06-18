package tts.chapter08;

public class Circle implements Measurable {
    /**
     * 圆的半径
     */
    private double radius;

    /**
     * 带参构造方法
     * @param aradius 圆的半径
     */
    public Circle(double aradius) {
        radius = aradius;
    }

    /**
     * 计算并返回圆的周长
     * @return 圆的周长
     */
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    /**
     * 计算并返回圆的面积
     * @return 圆的面积
     */
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    /**
     * 重写toString
     * @return 图形信息
     */
    @Override
    public String toString() {
        return "圆形{" + "圆半径=" + radius +
                ", 周长=" + getPerimeter() +
                ", 面积=" + getArea() + '}';
    }
}
