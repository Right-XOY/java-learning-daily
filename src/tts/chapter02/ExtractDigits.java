package tts.chapter02;

public class ExtractDigits {
    void main() {
        String num = IO.readln("请输入一个三位正整数：");
        int num1 = Integer.parseInt(num);
        int ge = num1 % 10;
        int shi = num1 / 10 % 10;
        int bai = num1 / 100;
        IO.println(ge + "  " + shi + "  " + bai);
    }
}