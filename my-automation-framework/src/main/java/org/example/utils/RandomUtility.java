package org.example.utils;

import org.example.config.ConfigManager;
import org.example.logger.Log;

import java.util.concurrent.ThreadLocalRandom;

public final class RandomUtility {
    private static final String LOG_NAME = "Random Utility";
    private static final String EN_LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";

    private RandomUtility() {
    }

    public static String getRandomString() {
        int length = ConfigManager.getInstance().getCommonConfigSchema().randomStringLength();
        return getRandomString(length);
    }

    public static String getRandomString(int length) {
        Log.write(LOG_NAME, "Getting random string");
        String chars = EN_LETTERS + DIGITS;
        return ThreadLocalRandom.current()
                .ints(length, 0, chars.length())
                .mapToObj(chars::charAt)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                .toString();
    }

    public static int getRandomInt() {
        return getRandomInt(ConfigManager.getInstance().getCommonConfigSchema().randomIntMin(),
                ConfigManager.getInstance().getCommonConfigSchema().randomIntMax());
    }

    public static int getRandomInt(int min, int max) {
        Log.write(LOG_NAME, "Getting random number");
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
