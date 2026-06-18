package tts.chapter04;

/**
 * 输入一个int范围内的整数，从个位开始逆序输出每一位数字（方法一）
 * @author tts
 */

public class DigitReverse1 {
    void main() {
        // 读取输入
        String str = IO.readln("请输入一个int范围内的整数：");
        int num = Integer.parseInt(str);

        // 循环取个位，直到数字变为0
        while (num > 0) {
            int digit = num % 10;  // 取个位
            IO.print(digit + " "); // 输出
            num = num / 10;        // 去掉个位
        }
    }
}