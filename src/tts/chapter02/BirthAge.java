package tts.chapter02;

public class BirthAge {
    void main() {
        String YearString = IO.readln("请输入当前年份：");
        String AgeString = IO.readln("请输入你的虚岁：");
        int year = Integer.parseInt(YearString);
        int age = Integer.parseInt(AgeString);
        int birth_age = year - age + 1;
        IO.println("我计算出你是" + birth_age + "出生的！");
    }
}
