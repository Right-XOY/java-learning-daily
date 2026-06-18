package tts.chapter03;

/**
 * 本程序用于计算体脂率并给出健康风险
 * @author tts
 */

public class BFR {
    void main() {
        // 年龄（单位周年）
        int age;
        // 性别（男1、女0）
        int gender;
        // 体重（单位千克）
        double mass;
        // 身高（单位米）
        double heightMeters;
        // 体重指数
        double BMI;
        // 体脂率（%）
        int BFR;

        IO.println("本程序用于计算体脂率并给出健康风险。");

        // 1. 获取用户的年龄数据（单位周年）
        String ageString = IO.readln("请输入你的年龄（单位：周年）");
        age = Integer.parseInt(ageString);

        // 验证用户输入
        if (age <= 0) {
            IO.println("输入年龄数据不合法。输入错误！退出程序！");
            // 退出程序
            System.exit(0);
        }

        // 2. 获取用户的性别数据（男、女）
        String genderString = IO.readln("请输入你的性别（男、女）");
        gender = switch(genderString) {
            case "男" -> 1;
            case "女" -> 0;
            default -> -1;
        };

        // 验证用户输入
        if (gender == -1) {
            IO.println("输入的性别不合法。输出错误！退出程序！");
            // 退出程序
            System.exit(0);
        }

        // 3. 获取用户的身高数据（单位厘米）
        String heightString = IO.readln("请输入你的身高（单位：厘米）");
        double heightCentimeters = Double.parseDouble(heightString);

        // 验证用户输入
        if (heightCentimeters <= 0) {
            IO.println("输入身高数据不合法。输入错误！退出程序！");
            // 退出程序
            System.exit(0);
        }

        // 4. 获取用户的体重数据（单位斤）
        String massJinsString = IO.readln("请输入你的体重（单位：斤）");
        double massJins = Double.parseDouble(massJinsString);

        // 验证用户输入
        if (massJins <= 0) {
            IO.println("输入体重数据不合法。输入错误！退出程序！");
            // 退出程序
            System.exit(0);
        }

        // 单位转换
        mass = massJins / 2;
        heightMeters = heightCentimeters / 100;

        // 3. 计算BMI值,不保留小数
        BMI = mass / (heightMeters * heightMeters);

        // 4. 计算体脂率并四舍五入取整
        double BFPDouble = 1.2 * BMI + 0.23 * age - 5.4 - 10.8 * gender;
        BFR = (int)Math.round(BFPDouble);

        // 5. 输出体脂率
        IO.println("你的体脂率是：" + BFR + "%");

        // 6. 根据BFP值输出相关的健康风险
        if (gender == 1) {
            if (BFR < 6) {
                IO.println("你的健康风险是：过低");
            } else if (BFR < 13) {
                IO.println("你的健康风险是：低");
            } else if (BFR < 19) {
                IO.println("你的健康风险是：正常");
            } else if (BFR < 24) {
                IO.println("你的健康风险是：偏胖");
            } else if (BFR < 29) {
                IO.println("你的健康风险是：肥胖");
            } else {
                IO.println("你的健康风险是：痴肥");
            }
        } else {
            if (BFR < 10) {
                IO.println("你的健康风险是：过低");
            } else if (BFR < 17) {
                IO.println("你的健康风险是：低");
            } else if (BFR < 23) {
                IO.println("你的健康风险是：正常");
            } else if (BFR < 30) {
                IO.println("你的健康风险是：偏胖");
            } else if (BFR < 40) {
                IO.println("你的健康风险是：肥胖");
            } else {
                IO.println("你的健康风险是：痴肥");
            }
        }
    }
}