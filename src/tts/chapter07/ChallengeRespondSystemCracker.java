package tts.chapter07;

/***
 * 密码验证仿真破解所有可能的原始PIN
 * @author tts
 */

public class ChallengeRespondSystemCracker {
    void main() {
        // 随机挑战数组
        int[] numbers = new int[10];

        // 打乱的实际PIN
        int randPIN;
        // 用户输入的密码
        int userNumber = -1;

        IO.println("密码系统");

        // 随机生成挑战（1~3）
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 3 + 1);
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
                if (c != ' ') {
                    cleanedStr += c;
                }
            }

            // 转换为整数
            try {
                userNumber = Integer.parseInt(cleanedStr);
            } catch (NumberFormatException e) {
                IO.println("输入格式错误，请输入数字！");
                retryCount++;
                continue;
            }

            // 验证密码
            // 不再用固定的PIN，而是直接以用户输入的数字作为randPIN来反推
            loginSuccess = true;
            break;
        }

        if (!loginSuccess) {
            IO.println("账号锁定！");
            return;
        }

        IO.println("用户输入的正确密码：" + userNumber);
        IO.println("该密码可能对应的所有原始PIN如下：");

        // 1. 把用户输入的5位数字拆分成单个数字
        int[] targetDigits = new int[5];
        int temp = userNumber;
        for (int i = 4; i >= 0; i--) {
            targetDigits[i] = temp % 10;
            temp /= 10;
        }

        // 2. 为每一位找出所有可能的索引（即numbers中等于该位数字的位置）
        int[][] possibleIndices = new int[5][];
        for (int i = 0; i < 5; i++) {
            int count = 0;
            // 先统计每个位置有多少个可能的索引
            for (int j = 0; j < 10; j++) {
                if (numbers[j] == targetDigits[i]) {
                    count++;
                }
            }
            possibleIndices[i] = new int[count];
            int idx = 0;
            // 再把这些索引存进去
            for (int j = 0; j < 10; j++) {
                if (numbers[j] == targetDigits[i]) {
                    possibleIndices[i][idx++] = j;
                }
            }
        }

        // 3. 组合所有可能的索引，生成所有可能的PIN
        // 5重循环实现组合
        for (int d0 : possibleIndices[0]) {
            for (int d1 : possibleIndices[1]) {
                for (int d2 : possibleIndices[2]) {
                    for (int d3 : possibleIndices[3]) {
                        for (int d4 : possibleIndices[4]) {
                            IO.println(d0 + "" + d1 + "" + d2 + "" + d3 + "" + d4);
                        }
                    }
                }
            }
        }
    }
}