package tts.chapter02;

/**
 * 本程序用于读取两个 1000 以内的正整数，计算它们的比值并四舍五入保留 2 位小数，最后分别输出该值的整数部分和小数部分。
 * @auther 屠天晟
 */
public class RatioSplitter {
    void main() {
        //读取正整数并转化为整数类型，存入变量中
        String a = IO.readln("请输入第一个正整数：");
        String b = IO.readln("请输入第二个正整数：");
        int A = Integer.parseInt(a);
        int B = Integer.parseInt(b);
        //计算 A/B 的比值，乘以100后四舍五入取整，得到保留两位小数的结果
        double ratio = Math.round((double) A / B * 100);
        //拆分出整数部分：将放大100倍后的值除以100
        int intPart = (int) (ratio / 100);
        //拆分出小数部分：将放大100倍后的值对100取余
        int decPart = (int) (ratio % 100);
        IO.println("整数部分：" + intPart + " " + "小数部分：" + decPart);
    }
}
