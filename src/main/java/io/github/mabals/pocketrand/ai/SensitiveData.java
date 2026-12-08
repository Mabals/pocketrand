package io.github.mabals.pocketrand.ai;

import java.util.regex.Pattern;

/** Removes data the AI must never see (POPIA): long numbers such as account and card numbers. */
public final class SensitiveData {
    private static final Pattern LONG_NUMBER = Pattern.compile("\\b\\d{8,}\\b");

    private SensitiveData() {
    }

    public static String mask(String text) {
        return text == null ? null : LONG_NUMBER.matcher(text).replaceAll("[number removed]");
    }
}