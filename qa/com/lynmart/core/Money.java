package com.lynmart.core;

/** Amounts are whole Vietnamese đồng stored as long (the old app used double/REAL). */
public final class Money {
    private Money() {}

    /** 25000 → "25.000đ"; negative values keep their sign. Independent of the device locale. */
    public static String format(long vnd) {
        String digits = String.valueOf(Math.abs(vnd));
        StringBuilder sb = new StringBuilder();
        int lead = digits.length() % 3;
        for (int i = 0; i < digits.length(); i++) {
            if (i > 0 && (i - lead) % 3 == 0) sb.append('.');
            sb.append(digits.charAt(i));
        }
        return (vnd < 0 ? "-" : "") + sb + "đ";
    }

    /** Parses user input such as "25000", "25.000" or "25,000đ"; returns -1 when it is not a whole amount. */
    public static long parse(String text) {
        if (text == null) return -1;
        String s = text.trim().replace("đ", "").replace("Đ", "").replace(".", "").replace(",", "").replace(" ", "");
        if (s.isEmpty() || s.length() > 13) return -1;
        for (int i = 0; i < s.length(); i++) if (!Character.isDigit(s.charAt(i))) return -1;
        return Long.parseLong(s);
    }

    /** discount = floor(subTotal × percent / 100), never more than the subtotal. */
    public static long percentOf(long subTotal, int percent) {
        if (subTotal <= 0 || percent <= 0) return 0;
        long d = subTotal * Math.min(percent, 100) / 100;
        return Math.min(d, subTotal);
    }
}
