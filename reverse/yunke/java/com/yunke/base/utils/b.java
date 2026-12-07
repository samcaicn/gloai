package com.yunke.base.utils;
public class b {

    public b()
    {
        return;
    }

    public static String a(String p3, String p4)
    {
        try {
            if ((p3 != null) && ((!p3.isEmpty()) && ((p4 != null) && (!p4.isEmpty())))) {
                java.nio.charset.Charset v1_1 = new javax.crypto.spec.SecretKeySpec(com.yunke.base.utils.b.b(p4), "AES");
                String v4_3 = javax.crypto.Cipher.getInstance("AES/ECB/PKCS5Padding");
                v4_3.init(2, v1_1);
                return new String(v4_3.doFinal(java.util.Base64.getDecoder().decode(p3)), java.nio.charset.StandardCharsets.UTF_8);
            } else {
                return 0;
            }
        } catch (Exception) {
            return 0;
        }
    }

    public static byte[] b(String p3)
    {
        byte[] v1_1 = new byte[16];
        System.arraycopy(java.security.MessageDigest.getInstance("MD5").digest(p3.getBytes(java.nio.charset.StandardCharsets.UTF_8)), 0, v1_1, 0, 16);
        return v1_1;
    }
}
