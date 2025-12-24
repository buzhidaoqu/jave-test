package com.plj.judge;

import java.util.Scanner;

public class IfDemo {
    public static void main(String[] args) {
        // 练习1：体温测量
        // 需求：定义一个变量表示人的体温，对体温进行判断是否大于等于38度，如果超过打印语音警告
        double temperature = 37.5;
        if (temperature >= 38) {
            System.out.println("发烧了，请及时就医！");
        } else {
            System.out.println("正常");
        }

        /**
         * 练习2优惠券
         * 需求：很多App都有不同的优惠券
         * 假设，现在有以下优惠券
         * 全场商品满10减8
         * 全场商品满50减30
         * 全场商品满100减50
         * 全场商品满200减90
         * 会员卡：全场8折
         * 请问：会员卡和优惠券不能同时使用，最优惠的价格是多少？
         */

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入您要购买的商品总金额：");
        double price = scanner.nextDouble();
        // 2. 定义变量记录使用优惠券之后, 可以少付的钱
        double discountPrice = 0;
        if (price > 0) {
            if (price < 10)
                discountPrice = 0;
            else if (price < 50)
                discountPrice = 8;
            else if (price < 100)
                discountPrice = 30;
            else if (price < 200)
                discountPrice = 50;
            else
                discountPrice = 90;
        } else {
            System.out.println("商品价格有误");
        }
        // System.out.println("使用优惠券之后，可以少付的钱：" + discountPrice);

        // 4. 定义变量记录使用会员卡之后，可以少付的钱
        double memberPrice = price * 0.2;

        // 5. 判断
        if (discountPrice > memberPrice) {
            System.out.println("使用优惠券的价格更低：" + (price - discountPrice));
        } else {
            System.out.println("使用会员卡的价格更低：" + (price - memberPrice));
        }

    }

}
