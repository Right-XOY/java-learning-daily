package tts.chapter07;

/***
 * 密码验证仿真
 * @author tts
 */

public class PINDemo {
    void main() {
        // 用户原始PIN
        final int[] PIN = {4,0,1,1,8};

        // 随机挑战数组
        int[] numbers = new int [10];

        // 打乱的实际PIN
        int randPIN;
        // 用户输入的密码
        int userNumber;

        IO.println("密码系统");

        //  随机生成挑战
        for (int i = 0; i < numbers.length; i++) {
            // 随机生成整数123
            numbers[i] = (int) (Math.random() * 3 +1);
        }

        // 计算打乱的实际PIN
        randPIN = 0;
        for (int i = 0; i < PIN.length; i++) {
            int n = PIN[i];
            int rand = numbers[n];
            randPIN = randPIN * 10 + rand;
        }

        // 输出信息
        IO.print("KEY：");
        for (int i = 0; i < numbers.length; i++) {
            IO.print(" " + i);
        }
        IO.println();
        IO.print("NUM：");
        for (int value : numbers) {
            IO.print(" " + value);
        }
        IO.println();

        // 用户输入的密码
        String numberStr = IO.readln("请输入5位PIN密码：");
        userNumber = Integer.parseInt(numberStr);

        // 验证密码
        boolean isValid = (userNumber == randPIN);
        if (isValid) {
            IO.println("登陆成功！");
        } else {
            IO.println("登陆失败！");
        }
    }
}