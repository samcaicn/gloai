package com.yunke.common.utils;
public class r {

    public r()
    {
        return;
    }

    public static String a(String p4)
    {
        try {
            byte[] v0_1 = java.security.MessageDigest.getInstance("MD5");
            v0_1.update(p4.getBytes());
            String v4_5 = new StringBuffer();
            byte[] v0_2 = v0_1.digest();
            int v1 = 0;
        } catch (java.security.NoSuchAlgorithmException) {
            return "";
        }
        while (v1 < v0_2.length) {
            String v2_1 = v0_2[v1];
            if (v2_1 < null) {
                v2_1 += 256;
            }
            if (v2_1 < 16) {
                v4_5.append("0");
            }
            v4_5.append(Integer.toHexString(v2_1));
            v1++;
        }
        return v4_5.toString();
    }
}
