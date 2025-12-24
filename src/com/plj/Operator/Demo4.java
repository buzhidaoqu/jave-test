package com.plj.Operator;

public class Demo4 {
    public static void main(String[] args) {
        // 9. 字符串的+操作
        // - 当+操作中出现字符串时，此时就是字符串的连接符，会将前后的数据进行拼接，并产生一个新的字符串。
        String str = 1 + 2 + "abc" + 2 + 1;
        System.out.println(str); // 3abc21

        // 10. 字符的+操作
        // 当+操作中出现了字符，会拿着字符到计算机内置的ASCII码表中去查对应的数字，然后再进行计算。
        /*
         * ASCII码表中：
         * 'a' ----- 97
         * 'A' ----- 65
         */
        char c1 = 'a';
        int c2 = 32;
        char c3 = (char) (c1 - c2);
        System.out.println(c3); // A

    }
}
