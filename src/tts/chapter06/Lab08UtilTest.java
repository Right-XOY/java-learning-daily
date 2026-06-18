package tts.chapter06;

import java.util.Arrays;

public class Lab08UtilTest {
    public static void main(String[] args) {
        int[] array = {4, 9, 10, 2};
        IO.println("逆序前：" + Arrays.toString(array));
        Lab08Util.reverse(array);
        IO.println("逆序后：" + Arrays.toString(array));
        String test1 = "Was it a bar or a bat I saw";
        String test2 = "See you";
        String test3 = "A man a plan a canal Panama";

        IO.println("\"" + test1 + "\" 是否为回文：" + Lab08Util.isPalindrome(test1));
        IO.println("\"" + test2 + "\" 是否为回文：" + Lab08Util.isPalindrome(test2));
        IO.println("\"" + test3 + "\" 是否为回文：" + Lab08Util.isPalindrome(test3));
    }
}