package com.yunke.common.utils;
public class d {
    public static final String a = "";
    public static final String b = "";
    private static final String c = "";
    private static final String d = "DES";
    private static final String e = "DES/CBC/PKCS5Padding";

    static d()
    {
        com.yunke.common.utils.d.a = com.yunke.common.i.c().b();
        com.yunke.common.utils.d.b = com.yunke.common.i.c().p();
        com.yunke.common.utils.d.c = com.yunke.common.i.c().f();
        return;
    }

    public d()
    {
        return;
    }

    public static byte[] a(String p6)
    {
        int v0_1 = (p6.length() / 2);
        byte[] v1 = new byte[v0_1];
        int v2 = 0;
        int v3 = 0;
        while (v2 < v0_1) {
            byte v4_4 = (v3 + 1);
            int v5_0 = p6.charAt(v3);
            v3 += 2;
            v1[v2] = ((byte) (com.yunke.common.utils.d.h(p6.charAt(v4_4)) | (com.yunke.common.utils.d.h(v5_0) << 4)));
            v2++;
        }
        return v1;
    }

    public static String b(String p1)
    {
        return com.yunke.common.utils.d.c(p1, com.yunke.common.utils.d.b);
    }

    public static String c(String p3, String p4)
    {
        String v4_1 = com.yunke.common.utils.d.f(p4);
        javax.crypto.Cipher v0_1 = javax.crypto.Cipher.getInstance("DES/CBC/PKCS5Padding");
        v0_1.init(2, v4_1, new javax.crypto.spec.IvParameterSpec(com.yunke.common.utils.d.c.getBytes()));
        return new String(v0_1.doFinal(android.util.Base64.decode(p3.getBytes(), 2)));
    }

    public static String d(String p1)
    {
        return com.yunke.common.utils.d.e(p1, com.yunke.common.utils.d.a);
    }

    public static String e(String p3, String p4)
    {
        try {
            int v4_1 = com.yunke.common.utils.d.f(p4);
            javax.crypto.Cipher v0_1 = javax.crypto.Cipher.getInstance("DES/CBC/PKCS5Padding");
            v0_1.init(1, v4_1, new javax.crypto.spec.IvParameterSpec(com.yunke.common.utils.d.c.getBytes()));
            return android.util.Base64.encodeToString(v0_1.doFinal(p3.getBytes()), 2);
        } catch (Exception) {
            return 0;
        }
    }

    private static javax.crypto.SecretKey f(String p1)
    {
        return javax.crypto.SecretKeyFactory.getInstance("DES").generateSecret(new javax.crypto.spec.DESKeySpec(p1.getBytes()));
    }

    public static void g(String[] p1)
    {
        String v1_1 = com.yunke.common.utils.d.d("111111");
        System.out.println(v1_1);
        System.out.println(com.yunke.common.utils.d.b(v1_1));
        return;
    }

    private static int h(char p1)
    {
        int v1_1;
        if (p1 < 97) {
            if (p1 < 65) {
                v1_1 = (p1 - 48);
            } else {
                v1_1 = (p1 - 55);
            }
        } else {
            v1_1 = (p1 - 87);
        }
        return (v1_1 & 15);
    }
}
