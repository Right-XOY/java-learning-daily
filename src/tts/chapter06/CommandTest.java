package tts.chapter06;

public class CommandTest {
    void main(String[] args) {
        if (args.length == 0) {
            IO.print("你好！匿名者");
        } else {
            IO.print("你好！");
            for (int i = 0; i < args.length; i++) {
                IO.print(args[i]);
            }
        }
    }
}