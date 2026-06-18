package tts.chapter07;

/**
 * 数组翻倍，创建长度为原数组2倍的新数组
 * 偶数下标i对应的元素值为原数组下标i/2的元素值×2
 * @author tts
 */

public class ArrayDouble {
    void main() {
        // 1. 输入数组长度
        int length = Integer.parseInt(IO.readln("请输入数组长度: "));

        // 2. 一行输入所有元素（空格分隔）
        String line = IO.readln("请输入" + length + "个数组元素: ");
        String[] parts = line.split(" ");

        int[] array = new int[length];
        for (int i = 0; i < length; i++) {
            array[i] = Integer.parseInt(parts[i]);
        }

        // 3. 创建双倍长度新数组
        int[] doubleArray = new int[length * 2];
        for (int i = 0; i < doubleArray.length; i++) {
            if (i % 2 == 0) {
                doubleArray[i] = array[i / 2] * 2;
            }
            // 奇数下标默认是 0，不用处理
        }

        // 4. 输出原数组
        IO.print("原数组 array: ");
        for (int v : array) {
            IO.print(v + " ");
        }
        IO.println();

        // 5. 输出翻倍后的新数组
        IO.print("翻倍数组 doubleArray: ");
        for (int v : doubleArray) {
            IO.print(v + " ");
        }
        IO.println();
    }
}
