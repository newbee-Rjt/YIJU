package com.project.lease.common.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
public class NameGeneratorUtil{
    private static final String LETTERS_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String LETTERS_UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SPECIAL_CHARS = "_"; // 限制特殊字符，避免用户名包含不合法字符

    private static final Random random = new Random();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");

    /**
     * 生成随机字符串用户名
     * @param length 用户名长度
     * @param includeNumber 是否包含数字
     * @return 生成的用户名
     */
    public static String generateRandomString(int length, boolean includeNumber) {
        if (length < 3) {
            throw new IllegalArgumentException("用户名长度不能小于3");
        }

        StringBuilder characters = new StringBuilder(LETTERS_LOWER);
        if (includeNumber) {
            characters.append(NUMBERS);
        }

        StringBuilder username = new StringBuilder();
        // 确保用户名以字母开头
        username = username.append(LETTERS_LOWER.charAt(random.nextInt(LETTERS_LOWER.length())));

        for (int i = 1; i < length; i++) {
            int index = random.nextInt(characters.length());
            username.append(characters.charAt(index));
        }

        return username.toString();
    }

    /**
     * 生成带时间戳的用户名
     * @param prefix 前缀
     * @return 生成的用户名
     */
    public static String generateWithTimestamp(String prefix) {
        String timestamp = dateFormat.format(new Date());
        return prefix.toLowerCase() + "_" + timestamp + generateRandomNumber(2);
    }

    /**
     * 生成UUID简化版用户名
     * @return 生成的用户名
     */
    public static String generateFromUUID() {
        // 取UUID的前8位和后8位，确保唯一性同时缩短长度
        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        return uuid.substring(0, 8) + uuid.substring(24) + generateRandomNumber(2);
    }

    /**
     * 生成指定长度的随机数字
     * @param length 数字长度
     * @return 随机数字字符串
     */
    public static String generateRandomNumber(int length) {
        if (length <= 0) {
            return "";
        }

        StringBuilder number = new StringBuilder();
        for (int i = 0; i < length; i++) {
            number.append(NUMBERS.charAt(random.nextInt(NUMBERS.length())));
        }
        return number.toString();
    }
}
