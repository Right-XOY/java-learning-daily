package tts.chapter05;

import javax.naming.Name;

public class ScoreTable {
    /**
     * 成绩单
     */
    private Score[] list;
    /**
     * 学生人数
     */
    private int numberOfStudents;

    /**
     * 计算平均值
     * @return 成绩的平均值; 如果成绩单没有成绩，则返回-1
     */
    public double getAverage() {
        if (numberOfStudents == 0) {
            return -1;
        }
        double sum = 0;
        for (Score score : list) {
            sum += score.getScore();
        }
        return sum / numberOfStudents;
    }
    /**
     * 计算方差
     * @return 成绩的方差; 如果成绩单没有成绩，则返回-1
     */
    public double getVariance() {
        if (numberOfStudents == 0) {
            return -1;
        }
        double avg = getAverage();
        double sum = 0;
        for (int i = 0; i < numberOfStudents; i++) {
            double diff = list[i].getScore() - avg;
            sum += diff * diff;
        }
        return sum / numberOfStudents;
    }

    /**
     * 计算偏度
     * @return 偏度; 学生数<3返回-1
     */
    public double getSkewness() {
        if (numberOfStudents < 3) {
            return -1;
        }
        double avg = getAverage();
        double std = Math.sqrt(getVariance());
        if (std == 0) {
            return 0;
        }
        double sumCube = 0;
        for (int i = 0; i < numberOfStudents; i++) {
            double z = (list[i].getScore() - avg) / std;
            sumCube += z * z * z;
        }
        double n = numberOfStudents;
        return (n / ((n - 1) * (n - 2))) * sumCube;
    }

    /**
     * 读取并设置学生人数
     * 如果输入为0，提示用户人数必须为正数
     */
    private void readNumberOfStudents() {
        String numberStr = IO.readln("请输入学生人数：");
        numberOfStudents = Integer.parseInt(numberStr);
        if (numberOfStudents == 0) {
            IO.println("学生人数需要是正数。");
            numberOfStudents = Integer.parseInt(numberStr);
        }
    }

    /**
     * 录入数据
     */
    public void readInput() {
        // 读取学生人数
        readNumberOfStudents();
        // 初始化list数组对象（成绩单）
        list = new Score[numberOfStudents];
        for (int i = 0; i < numberOfStudents; i++) {
            list[i] = new Score();
            String name = IO.readln("请输入第" + (i + 1) + "位学生名字");
            list[i].setName(name);
            String nextStr = IO.readln("请输入" + name + "成绩：");
            int next =  Integer.parseInt(nextStr);

            while (next < 0 || next > 100) {
                IO.println("成绩需要在[0,100]内");
                nextStr = IO.readln("请输入" + name + "成绩：");
                next =  Integer.parseInt(nextStr);
            }
            list[i].setScore(next);
        }
    }

    /**
     * 判断成绩单是否按成绩从小到大升序排列
     * @return 升序返回true，否则返回false；无学生也返回true
     */
    public boolean isAscendingSorted() {
        if (numberOfStudents <= 1) {
            return true;
        }
        for (int i = 0; i < numberOfStudents - 1; i++) {
            int currentScore = list[i].getScore();
            int nextScore = list[i+1].getScore();
            if (nextScore < currentScore) {
                return false;
            }
        }
        return true;
    }

    /**
     * 私有方法：将单个学生记录插入到前面有序部分
     * @param endIndex 前面有序部分的末尾下标
     * @param entry 待插入的学生对象
     */
    private void insert(Score entry, int endIndex) {
        int i;
        for (i = endIndex; i >= 0 && list[i].getScore() > entry.getScore(); i--) {
            list[i + 1] = list[i];
        }
        list[i + 1] = entry;
    }

    /**
     * 插入排序：对学生成绩从小到大升序排序
     */
    public void insertionSort() {
        if (numberOfStudents <= 1) {
            return;
        }
        // 从第二个元素开始，依次插入前面有序区
        for (int i = 1; i < numberOfStudents; i++) {
            Score entry = list[i];
            insert(entry, i - 1);
        }
    }

    /**
     * 输出成绩单
     */
    public void writeOutput() {
        IO.println("成绩单");
        for (int i = 0; i < numberOfStudents; i++) {
            list[i].writeOutput();
        }
    }
}