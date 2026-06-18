package tts.chapter07;

/**
 * 字符串查找，在字符串数组中查找指定字符串，
 * 若找到则输出其最小下标，否则输出-1
 * @author tts
 */

public class StringSearch {
    void main() {
        // 1. 输入数组长度
        int length = Integer.parseInt(IO.readln("请输入字符串数组长度: "));

        // 2. 一次性输入所有字符串（空格分隔）
        String line = IO.readln("请输入" + length + "个字符串: ");
        String[] arr = line.split(" ");

        // 3. 输入要查找的目标字符串
        String target = IO.readln("请输入要查找的字符串: ");

        // 4. 查找最小下标
        int index = -1;
        for (int i = 0; i < length; i++) {
            if (arr[i].equals(target)) {
                index = i;
                break; // 找到第一个就停止，保证最小下标
            }
        }

        // 5. 输出结果
        if (index != -1) {
            IO.println("字符串 \"" + target + "\" 在数组中的最小下标为: " + index);
        } else {
            IO.println(-1);
        }
    }
}