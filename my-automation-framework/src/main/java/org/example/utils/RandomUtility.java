package org.example.utils;

import org.example.config.ConfigManager;

import java.util.concurrent.ThreadLocalRandom;

public final class RandomUtility {
    private static final String EN_LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";

    public static String getRandomString() {
        int length = ConfigManager.getInstance().getRandomStringLength();
        return getRandomString(length);
    }

    public static String getRandomString(int length) {
        String chars = EN_LETTERS +  DIGITS;
        return ThreadLocalRandom.current()
                .ints(length, 0, chars.length())
                .mapToObj(chars::charAt)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                .toString();
    }

    public static int  getRandomInt(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
