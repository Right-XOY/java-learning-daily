package tts.chapter01;

public class Welcome {
    void main() {
        //存储用户输入的学号
        String num = IO.readln("请输出你的学号：");
        //存储用户输入的姓名
        String name = IO.readln("请输出你的姓名：");
        IO.println();
        //输出用户信息
        IO.println("你好：" + name);
        IO.println("你的学号是：" + num);
    }
}
