package tts.chapter03;

public class EnumDemo {
    void main() {
        // 声明枚举变量dir并赋值为UP
        DirectionEnum dir = DirectionEnum.LEFT;

        // 使用switch语句根据dir的值输出对应方向
        switch(dir) {
            case UP ->
                IO.println("上");
            case DOWN ->
                IO.println("下");
            case LEFT ->
                IO.println("左");
            case RIGHT ->
                IO.println("右");
            default ->
                IO.println("未知方向");
        }
    }
}
