package tts.chapter03;

/**
 * 本程序用于计算体重指数并给出健康风险
 * @author 屠天晟
 */

public class BMI {
    void main() {
        // 体重（单位千克）
        double mass;
        // 身高（单位米）
        double heightMeters;
        // 体重指数
        double BMI;

        IO.println("本程序用于计算体重指数并给出健康风险。");
        // 1. 获取用户的身高数据（单位米）
        String heightString = IO.readln("请输入你的身高（单位米）");
        heightMeters = Double.parseDouble(heightString);

        // 验证用户输入
        if (heightMeters <= 0) {
            IO.println("输入身高数据不是正数。输入错误！退出程序！");
            // 退出程序
            System.exit(0);
        }

        // 2. 获取用户的体重数据（单位斤）
        String massJinsString = IO.readln("请输入你的体重（单位斤）");
        double massJins = Double.parseDouble(massJinsString);

        // 验证用户输入
        if (massJins <= 0) {
            IO.println("输入体重数据不是正数。输入错误！退出程序！");
            // 退出程序
            System.exit(0);
        }

        // 单位转换
        mass = massJins / 2;

        // 3. 计算BMI值并保留2位有效小数
        BMI = mass / (heightMeters * heightMeters);
        BMI = Math.round(BMI * 100) / 100.0;

        // 4. 输出BMI值
        IO.println("你的体重指数BMI是：" + BMI);

        // 5. 根据BMI值输出相关的健康风险
        if (BMI < 18.5) {
            IO.println("你的健康风险是：过轻");
        }
        else if (BMI < 25) {
            IO.println("你的健康风险是：正常体重");
        }
        else if (BMI < 30) {
            IO.println("你的健康风险是：超重");
        }
        else {
            IO.println("你的健康风险是：肥胖");
        }
    }
}
