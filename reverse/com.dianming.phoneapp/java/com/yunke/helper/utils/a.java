package com.yunke.helper.utils;
public class a {
    public static final String a = "utf-8";
    public static final String b = "AES/CBC/PKCS5Padding";
    public static final String c = "AES";
    public static final String d = "B594YN2OXWFZ3GVP";

    public a()
    {
        return;
    }

    public static String a(String p2, String p3)
    {
        return com.yunke.helper.utils.a.b(p2, p3.getBytes("utf-8"), p3.getBytes("utf-8"));
    }

    public static String b(String p2, byte[] p3, byte[] p4)
    {
        javax.crypto.spec.SecretKeySpec v0_1 = new javax.crypto.spec.SecretKeySpec(p3, "AES");
        String v3_4 = javax.crypto.Cipher.getInstance("AES/CBC/PKCS5Padding");
        v3_4.init(2, v0_1, new javax.crypto.spec.IvParameterSpec(p4));
        return new String(v3_4.doFinal(android.util.Base64.decode(p2, 0)), "utf-8");
    }
}
