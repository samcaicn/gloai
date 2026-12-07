package com.yunke.whats4b.util;
public class WeixinMD5 {

    public WeixinMD5()
    {
        return;
    }

    public static String getMd5Value(String p4)
    {
        try {
            String v0_1 = java.security.MessageDigest.getInstance("MD5");
            v0_1.update(p4.getBytes());
            String v4_6 = new StringBuffer();
            String v0_7 = v0_1.digest();
            int v1_0 = 0;
        } catch (String v4_2) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("WeixinMD5 getMd5Value caught exception -> ").append(v4_2.toString()).toString(), v4_2);
            return "";
        }
        while (v1_0 < v0_7.length) {
            String v2_1 = v0_7[v1_0];
            if (v2_1 < null) {
                v2_1 += 256;
            }
            if (v2_1 < 16) {
                v4_6.append("0");
            }
            v4_6.append(Integer.toHexString(v2_1));
            v1_0++;
        }
        return v4_6.toString();
    }

    public static final String n(byte[] p8)
    {
        String v0_1 = new char[16];
        v0_1 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
        try {
            String v1_4 = java.security.MessageDigest.getInstance("MD5");
            v1_4.update(p8);
            String v8_5 = v1_4.digest();
            String v1_5 = v8_5.length;
            char[] v2_1 = new char[(v1_5 * 2)];
            int v3 = 0;
            int v4 = 0;
        } catch (String v8_3) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("WeixinMD5 n caught exception -> ").append(v8_3.toString()).toString(), v8_3);
            return 0;
        }
        while (v3 < v1_5) {
            String v5_0 = v8_5[v3];
            int v6 = (v4 + 1);
            v2_1[v4] = v0_1[((v5_0 >> 4) & 15)];
            v4 = (v6 + 1);
            v2_1[v6] = v0_1[(v5_0 & 15)];
            v3++;
        }
        return new String(v2_1);
    }

    public static String stringToMD5(String p5)
    {
        try {
            String v5_5 = java.security.MessageDigest.getInstance("MD5").digest(p5.getBytes("UTF-8"));
            String v0_1 = new StringBuilder((v5_5.length * 2));
            String v1_1 = v5_5.length;
            int v2 = 0;
        } catch (String v5_1) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("WeixinMD5 stringToMD5 caught exception -> ").append(v5_1.toString()).toString(), v5_1);
            return 0;
        }
        while (v2 < v1_1) {
            String v3_1 = (v5_5[v2] & 255);
            if (v3_1 < 16) {
                v0_1.append("0");
            }
            v0_1.append(Integer.toHexString(v3_1));
            v2++;
        }
        return v0_1.toString();
    }
}
