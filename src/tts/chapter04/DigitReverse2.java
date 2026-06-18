package tts.chapter04;

/**
 * 输入一个int范围内的整数，从个位开始逆序输出每一位数字（方法二）
 * @author tts
 */

public class DigitReverse2 {
    void main() {
        // 读取输入的数字字符串
        String s = IO.readln("请输入一个int范围内的整数：");

        // 从最后一位开始向前遍历输出
        for (int i = s.length() - 1; i >= 0; i--) {
            IO.print(s.charAt(i) + " ");
        }
    }
}