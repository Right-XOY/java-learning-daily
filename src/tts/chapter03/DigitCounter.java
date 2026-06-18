package tts.chapter03;

/**
 * 本程序用于读取三位以内的整数并输出位数
 * @author tts
 */

public class DigitCounter {
    void main() {

        // 1.读取用户输入的整数
        String numString = IO.readln("请输入一个三位以内整数：");
        int num = Integer.parseInt(numString);

        // 2.校验输入内容合法性
        if (num < -999 || num > 999) {
            IO.println("输入整数不合法。输入错误！退出程序！");
            System.exit(0);
        }

        // 3.处理正负号
        if (num < 0) {
            num = -num;
        }

        // 4.计算位数
        int digitcount;
        if (num < 10) {
            digitcount = 1;
        } else if (num < 100) {
            digitcount = 2;
        }else {
            digitcount = 3;
        }

        // 5.输出结果
        IO.println("该整数的位数为：" + digitcount);
    }
}
