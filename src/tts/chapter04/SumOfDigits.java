package tts.chapter04;

/***
 * 本程序用于计算输入正整数的每位数之和
 * @author tts
 */

public class SumOfDigits {
    void main() {
        String numberString = IO.readln("请输入一个正整数：");
        int number = Integer.parseInt(numberString);
        // 记录该数的每位数之和
        int sum = 0;
        while (number != 0) {
            int digit = number % 10; // 获取个位数
            sum += digit;
            number = number / 10; // 删除个位数
        }
        IO.println(numberString + "的每位数之和为：" + sum);
    }
}
