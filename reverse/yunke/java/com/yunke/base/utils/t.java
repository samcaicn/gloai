package com.yunke.base.utils;
public class t {

    public t()
    {
        return;
    }

    public static long a(String p7)
    {
        java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'", java.util.Locale.ROOT);
        v0_1.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        try {
            java.util.Date v7_1 = v0_1.parse(p7);
        } catch (java.text.ParseException) {
            return 0;
        }
        if (v7_1 != null) {
            return (v7_1.getTime() / 1000);
        } else {
            return 0;
        }
    }
}
