package tts.chapter01;

public class o1_ {
    void main() {
        char digit = '1';
        String info = switch(digit) {
            case '1' -> "一";
            default -> "False";
            };
        System.out.println(info);
        }
    }
