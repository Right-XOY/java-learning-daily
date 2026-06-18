package tts.chapter07;

/**
 * 数组反转，输入数组，将其逆序排列后输出
 * @author tts
 */

public class ArrayReverse {
    void main() {
        // 1. 输入数组长度
        int length = Integer.parseInt(IO.readln("请输入数组长度: "));

        int[] array = new int[length];

        // 2. 输入数组元素
        String line = IO.readln("请输入" + length + "个数组元素：");
        String[] strArr = line.split(" ");
        for (int i = 0; i < length; i++) {
            array[i] = Integer.parseInt(strArr[i]);
        }

        // 3. 输出原数组
        IO.print("原数组: ");
        for (int v : array) {
            IO.print(v + " ");
        }
        IO.println();

        // 4. 反转数组
        for (int i = 0, j = length - 1; i < j; i++, j--) {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }

        // 5. 输出反转后数组
        IO.print("反转后: ");
        for (int v : array) {
            IO.print(v + " ");
        }
        IO.println();
    }
}