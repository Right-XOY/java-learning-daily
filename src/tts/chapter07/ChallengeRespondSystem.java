package tts.chapter07;

/***
 * 密码验证仿真
 * @author tts
 */

public class ChallengeRespondSystem {
    public static void main(String[] args) {
        // 用户原始PIN
        final int[] PIN = {4, 0, 1, 1, 8};

        // 随机挑战数组
        int[] numbers = new int[10];

        // 打乱的实际PIN
        int randPIN;
        // 用户输入的密码
        int userNumber;

        IO.println("密码系统");

        // 随机生成挑战（1~3）
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 3 + 1);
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

        int retryCount = 0;
        final int MAX_RETRY = 3;
        boolean loginSuccess = false;

        while (retryCount < MAX_RETRY) {
            // 用户输入的密码
            String numberStr = IO.readln("请输入5位PIN密码：");

            // 去掉所有空格
            String cleanedStr = "";
            for (int i = 0; i < numberStr.length(); i++) {
                char c = numberStr.charAt(i);
                if (c != ' ') { // 忽略空格
                    cleanedStr += c;
                }
            }

            // 转换为整数（处理异常防止输入非数字）
            try {
                userNumber = Integer.parseInt(cleanedStr);
            } catch (NumberFormatException e) {
                IO.println("输入格式错误，请输入数字！");
                retryCount++;
                continue;
            }

            // 验证密码
            if (userNumber == randPIN) {
                IO.println("登陆成功！");
                loginSuccess = true;
                break;
            } else {
                retryCount++;
                if (retryCount < MAX_RETRY) {
                    IO.println("密码错误，您还有 " + (MAX_RETRY - retryCount) + " 次机会。");
                }
            }
        }

        if (!loginSuccess) {
            IO.println("账号锁定！");
        }
    }
}