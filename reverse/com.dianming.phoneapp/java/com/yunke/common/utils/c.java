package com.yunke.common.utils;
public class c {
    public static final String a = "login.security@yunkecn";
    public static final String b = "ycode.security@yunkecn";
    private static final String c = "lian@yun_12345654321";
    private static final String d = "12345678";
    private static final String e = "DES";
    private static final String f = "DES/CBC/PKCS5Padding";

    public c()
    {
        return;
    }

    public static String a(String p1)
    {
        return com.yunke.common.utils.c.b(p1, "lian@yun_12345654321");
    }

    public static String b(String p3, String p4)
    {
        try {
            String v4_1 = com.yunke.common.utils.c.g(p4);
            javax.crypto.Cipher v0_1 = javax.crypto.Cipher.getInstance("DES/CBC/PKCS5Padding");
            v0_1.init(2, v4_1, new javax.crypto.spec.IvParameterSpec("12345678".getBytes()));
            return new String(v0_1.doFinal(android.util.Base64.decode(p3, 0)));
        } catch (Exception) {
            return 0;
        }
    }

    public static String c(String p1)
    {
        return com.yunke.common.utils.c.b(p1, "ycode.security@yunkecn");
    }

    public static String d(String p2)
    {
        return com.yunke.common.utils.c.e(p2, "login.security@yunkecn").replace("\n", "");
    }

    public static String e(String p3, String p4)
    {
        int v4_1 = com.yunke.common.utils.c.g(p4);
        javax.crypto.Cipher v0_1 = javax.crypto.Cipher.getInstance("DES/CBC/PKCS5Padding");
        v0_1.init(1, v4_1, new javax.crypto.spec.IvParameterSpec("12345678".getBytes()));
        return android.util.Base64.encodeToString(v0_1.doFinal(p3.getBytes()), 0);
    }

    public static String f(String p2)
    {
        return com.yunke.common.utils.c.e(p2, "ycode.security@yunkecn").replace("\n", "");
    }

    private static javax.crypto.SecretKey g(String p1)
    {
        return javax.crypto.SecretKeyFactory.getInstance("DES").generateSecret(new javax.crypto.spec.DESKeySpec(p1.getBytes()));
    }
}
