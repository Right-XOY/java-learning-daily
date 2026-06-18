package tts.chapter03;

/**
 * 本程序用于平时成绩查询
 * @author tts
 */

public class Grades {
    void  main() {
        // 用户输入的平时成绩等级
        String grader;
        // 等级对应的分数
        int score;

        // 1. 获取用户输入的平时成绩等级
        grader = IO.readln("请输入平时成绩等级：");

        // 2. 根据等级转化为对应的分数
        // 方法一，使用switch语句
//        switch (grader) {
//            case "A+","a+" -> {
//                score = 100;
//            }
//            case "A","a" -> {
//                score = 95;
//            }
//            case "A-","a-" -> {
//                score = 90;
//            }
//            case "B+","b+" -> {
//                score = 85;
//            }
//            case "B","b" -> {
//                score = 80;
//            }
//            case "B-","b-" -> {
//                score = 75;
//            }
//            case "C+","c+" -> {
//                score = 70;
//            }
//            case "C","c" -> {
//                score = 65;
//            }
//            case "C-","c-" -> {
//                score = 60;
//            }
//            case "D","d" -> {
//                score = 0;
//            }
//            default -> {
//                // 非法成绩等级情况
//                IO.println("输入错误！程序退出！");
//                score = -1;
//                System.exit(0);
//            }
//        }
        // 方法二，使用switch表达式
        score = switch (grader) {
            case "A+", "a+" -> 100;
            case "A", "a" -> 95;
            case "A-", "a-" -> 90;
            case "B+", "b+" -> 85;
            case "B", "b" -> 80;
            case "B-", "b-" -> 75;
            case "C+", "c+" -> 70;
            case "C", "c" -> 65;
            case "C-", "c-" -> 60;
            case "D", "d" -> 0;
            // 非法成绩等级情况
            default -> -1; // 此处不能省略
        };
        // 验证用户输入
        if (score == -1) {
            IO.println("输入错误！程序退出！");
            System.exit(0);
        }

        // 3. 输出结果
        IO.println("平时成绩等级：" + grader + ",其分数为：" + score);
    }
}