package tts.chapter06;

public class Lab08Util {
    private Lab08Util() {}
    /**
     * 对传入的int数组进行逆序
     * @param arr 待逆序的数组
     */
    public static void reverse(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    /**
     * 判断是否为回文数组
     * @param str 原始字符串
     * @return 判断结果
     */
    public static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        int left = 0;
        int right = str.length() - 1;
        boolean isPalindrome = true;

        while ((left < right) && isPalindrome) {
            while (left < right && Character.isWhitespace(str.charAt(left))) {
                left++;
            }

            while (left < right && Character.isWhitespace(str.charAt(right))) {
                right--;
            }

            char cLeft = Character.toLowerCase(str.charAt(left));
            char cRight = Character.toLowerCase(str.charAt(right));

            if (cLeft != cRight) {
                isPalindrome = false;
            } else {
                left++;
                right--;
            }
        }
        return isPalindrome;
    }
}