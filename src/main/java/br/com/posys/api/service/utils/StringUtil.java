package br.com.posys.api.service.utils;

import java.security.SecureRandom;

public class StringUtil {
    private static final String ALLOWED_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+";
    public static String generateRandomString(int length) {
        var random = new SecureRandom();
        var password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            var index = random.nextInt(ALLOWED_CHARACTERS.length());
            password.append(ALLOWED_CHARACTERS.charAt(index));
        }

        return password.toString();
    }
}
