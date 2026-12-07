package com.yunke.helper.vip;
public class a {
    private static final String a = "12345678";
    private static final String b = "DES";
    private static final String c = "DES/CBC/PKCS5Padding";
    private static final String d = "lian@yun_12345654321";

    public a()
    {
        return;
    }

    public static String a(String p1)
    {
        return com.yunke.helper.vip.a.b(p1, "lian@yun_12345654321");
    }

    public static String b(String p3, String p4)
    {
        String v4_1 = com.yunke.helper.vip.a.c(p4);
        javax.crypto.Cipher v0_1 = javax.crypto.Cipher.getInstance("DES/CBC/PKCS5Padding");
        v0_1.init(2, v4_1, new javax.crypto.spec.IvParameterSpec("12345678".getBytes()));
        return new String(v0_1.doFinal(android.util.Base64.decode(p3, 0)));
    }

    private static javax.crypto.SecretKey c(String p1)
    {
        return javax.crypto.SecretKeyFactory.getInstance("DES").generateSecret(new javax.crypto.spec.DESKeySpec(p1.getBytes()));
    }

    public static void d(String[] p3)
    {
        String[] v3_2 = com.yunke.helper.vip.a.a("fBxt6GyHCDRI+GBnVPmErWWo1T9EgrdOYUZKauHNj3tyDWMoWJ1ETy0RpmUL7ZLSvOD+mPsfVupzPo4U7gPW5W17NgOTUtiEJBdmpXJtNFNnRrY1S6zLDTtEWzZEI9YjA2Ptu+YzaPz/J99m3phltd+fw9yy7znJ9nboI7vkLezwOdiFNtCtGSIclGzu58/mAPUz4HwVbjihe8ZqrvR8DNR/EQNhYhrnLLo4tC/O86E=").split("x-");
        int v0_0 = 0;
        while (v0_0 < v3_2.length) {
            System.out.println(com.yunke.helper.vip.a.a(v3_2[v0_0]));
            v0_0++;
        }
        return;
    }
}
