package tts.chapter07;

/**
 * 二维数组每行最小值中的最大值
 * 输入二维数组，找出每行的最小值，再取这些最小值中的最大值
 * @author tts
 */

public class MatrixMinMax {
    void main() {
        // 1. 输入行数、列数
        int rows = Integer.parseInt(IO.readln("请输入二维数组的行数: "));
        int cols = Integer.parseInt(IO.readln("请输入二维数组的列数: "));

        int[][] matrix = new int[rows][cols];
        IO.println("请输入矩阵元素（共" + rows + "行，每行" + cols + "个数字：）");

        int maxOfMins = 0;

        // 2. 逐行输入并计算
        for (int i = 0; i < rows; i++) {
            String line = IO.readln("第" + (i + 1) + "行: ");
            String[] parts = line.split(" ");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = Integer.parseInt(parts[j]);
            }

            // 求当前行最小值
            int rowMin = matrix[i][0];
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < rowMin) {
                    rowMin = matrix[i][j];
                }
            }

            // 直接更新最小值中的最大值
            if (rowMin > maxOfMins) {
                maxOfMins = rowMin;
            }
        }

        // 3. 输出结果
        IO.println("各行最小值中的最大值: " + maxOfMins);
    }
}