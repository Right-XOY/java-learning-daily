package tts.chapter04;

/***
 * 该程序用于计算成绩的平均值、等级比例、最大值和最小值
 * @author tts
 */

public class ExamAverager {
    void main() {
        // 记录用户输入的成绩
        int next;
        // 成绩之和
        double sum;
        // 成绩个数
        int count;
        // 用户命令
        String answer;
        // 各等级计数
        int excellent = 0;
        int good = 0;
        int medium = 0;
        int pass = 0;
        int fail = 0;
        // 最大值和最小值
        int maxScore = Integer.MIN_VALUE;
        int minScore = Integer.MAX_VALUE;

        IO.println("该程序用于计算成绩的平均值。");

        do {
            // 计算每组成绩的平均值
            IO.println();
            IO.println("请输入成绩（输入负数表示本次成绩录入完毕）");
            // 1， 初始化操作
            sum = 0;
            count = 0;
            excellent = 0;
            good = 0;
            medium = 0;
            pass = 0;
            fail = 0;
            maxScore = Integer.MIN_VALUE;
            minScore = Integer.MAX_VALUE;
            // 2. 读取成绩
            String nextStr = IO.readln("请输入成绩：");
            next = Integer.parseInt(nextStr);
            while (next >= 0) {
                // 求和
                sum += next;
                // 次数累加
                count++;
                // 更新最大值、最小值
                if (next > maxScore) {
                    maxScore = next;
                }
                if (next < minScore) {
                    minScore = next;
                }
                // 按等级分类计数
                if (next >= 90 && next <= 100) {
                    excellent++;
                } else if (next >= 80 && next <= 89) {
                    good++;
                } else if (next >= 70 && next <= 79) {
                    medium++;
                } else if (next >= 60 && next <= 69) {
                    pass++;
                } else if (next >= 0 && next <= 59) {
                    fail++;
                } else {
                    IO.println("输入的成绩" + next + "超出范围，将不计入统计");
                    count--; // 无效成绩不计入总数
                    sum -= next;
                }
                // 读取下一个成绩
                nextStr = IO.readln("请输入成绩：");
                next = Integer.parseInt(nextStr);
            }
            // 3. 输出结果
            if (count > 0) {
                // 平均值
                IO.println("成绩平均值：" + (sum / count));

                // 最大值、最小值
                IO.println("成绩最大值：" + maxScore);
                IO.println("成绩最小值：" + minScore);

                // 各等级比例（保留2位小数）
                int excellentRate = (int) Math.round(100.0 * excellent / count);
                int goodRate = (int) Math.round(100.0 * good / count);
                int mediumRate = (int) Math.round(100.0 * medium / count);
                int passRate = (int) Math.round(100.0 * pass / count);
                int failRate = (int) Math.round(100.0 * fail / count);

                // 输出比例
                IO.println("成绩等级分布比例：");
                IO.println("优秀（90-100）：" + excellentRate + "%");
                IO.println("良好（80-89）：" + goodRate + "%");
                IO.println("中等（70-79）：" + mediumRate + "%");
                IO.println("及格（60-69）：" + passRate + "%");
                IO.println("不及格（0-59）：" + failRate + "%");
            } else {
                IO.println("没有成绩需要计算。");
            }
            // 询问是否继续程序
            answer = IO.readln("你需要计算其他组的成绩吗（输入yes继续，其他结束）");
        } while ("yes".equals(answer)); // "yes".equalsIgnoreCase(answer)
    }
}