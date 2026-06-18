package tts.chapter07;

/**
 * 成绩录入系统（偏度版）
 * @author tts
 */

public class ScoreTableSkewness {
    void main() {
        // 学生人数
        int numberOfStudents;
        // 存储学生姓名
        String[] student;
        // 存储学生成绩
        int[] score;

        // 均值、标准差、偏度
        double average;
        double std;
        double skewness;

        IO.println("成绩录入系统（偏度版）");

        // 1. 获取学生成绩
        String numberStr = IO.readln("请输入学生人数：");
        numberOfStudents = Integer.parseInt(numberStr);

        student = new String[numberOfStudents];
        score = new int[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            String name = IO.readln("请输入第" + (i + 1) + "位学生名字：");
            student[i] = name;
            String nexStr = IO.readln("请输入" + name + "成绩：");
            score[i] = Integer.parseInt(nexStr);
        }

        // 2. 计算均值、标准差、三阶中心矩
        double sum = 0;
        double squareSum = 0;
        double thirdCentralMoment = 0;

        // 先算总和和均值
        for (int value : score) {
            sum += value;
            squareSum += value * value;
        }
        average = sum / numberOfStudents;
        std = Math.sqrt(squareSum / numberOfStudents - average * average);

        // 计算三阶中心矩
        for (int value : score) {
            double diff = value - average;
            thirdCentralMoment += diff * diff * diff;
        }
        thirdCentralMoment /= numberOfStudents;

        // 计算偏度
        if (std == 0) {
            skewness = 0;
        } else {
            skewness = thirdCentralMoment / (std * std * std);
        }

        // 3. 显示结果
        IO.println("【成绩单】");
        IO.println("姓名\t成绩");
        for (int i = 0; i < numberOfStudents; i++) {
            IO.print(student[i] + "\t" + score[i]);
            IO.println("");
        }

        IO.println("【分析】");
        IO.println("平均值：" + average);
        IO.println("标准方差：" + std);
        IO.println("偏度：" + skewness);

        // 解释偏度含义
        if (skewness > 0) {
            IO.println("分布呈正偏（右偏）：低分较多，高分较少");
        } else if (skewness < 0) {
            IO.println("分布呈负偏（左偏）：高分较多，低分较少");
        } else {
            IO.println("分布对称");
        }
    }
}