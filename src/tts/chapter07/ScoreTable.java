package tts.chapter07;

/**
 * 成绩录入系统
 * @author tts
 */

public class ScoreTable {
    void main() {
        // 学生人数
        int numberOfStudents;
        // 存储学生姓名
        String [] student;
        // 存储学生成绩
        int [] score;

        // 均值
        double average;
        // 标准方差
        double std;
        IO.println("成绩录入系统");
        // 1. 获取学生成绩
        // 获取学生人数
        String numberStr = IO.readln("请输入学生人数：");
        numberOfStudents = Integer.parseInt(numberStr);

        // 初始化两个数组
        student = new String[numberOfStudents];
        score = new int[numberOfStudents];
        // 录入成绩信息（姓名+成绩）
        for  (int i = 0; i < numberOfStudents; i++) {
            // 姓名
            String name = IO.readln("请输入第" + ( i + 1 ) + "位学生名字：");
            student[i] = name;
            // 成绩
            String nexStr = IO.readln("请输入" + name + "成绩：");
            score[i] = Integer.parseInt(nexStr);
        }

        // 2. 计算成绩的均值和方差
        double sum = 0;
        double squareSum = 0;
//        for  (int i = 0; i < score.length; i++) {
//            sum += score[i];
//            squareSum += score[i] * score[i];
//        }
        // 使用for each语句计算
        for (int value : score) {
            sum += value;
            squareSum += value * value;
        }
        average = sum / numberOfStudents;
        std = Math.sqrt(squareSum / numberOfStudents - average * average);

        // 3. 显示结果
        IO.println("【成绩单】");
        IO.println("姓名\t成绩");
        // 输出成绩
        for (int i = 0; i < numberOfStudents; i++) {
            IO.print(student[i] + "\t" + score[i]);
            IO.println("");
        }
        IO.println("【分析】");
        IO.println("平均值：" + average + "\t" + "标准方差：" + std);
    }
}