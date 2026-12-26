package com.ecommerce.format;

public class AmountFormat {
    public static String formatearSoles(int centimos){
        String signo = centimos < 0 ? "-" : "";
        int absoluto = Math.abs(centimos);
        int soles = absoluto / 100;
        int restoCentimos = absoluto % 100;

        return String.format("%sS/%,d.%02d", signo, soles, restoCentimos);
    }
}
