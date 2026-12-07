package com.yunke.whats4b.util;
public class MD5Utils {
    protected static char[] HEX_DIGITS;
    public static char[] HEX_DIGITS1;
    protected static java.security.MessageDigest MESSAGE_DIGEST_5;

    static MD5Utils()
    {
        String v1_0 = new char[16];
        v1_0 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
        com.yunke.whats4b.util.MD5Utils.HEX_DIGITS = v1_0;
        Exception v0_3 = new char[16];
        v0_3 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
        com.yunke.whats4b.util.MD5Utils.HEX_DIGITS1 = v0_3;
        com.yunke.whats4b.util.MD5Utils.MESSAGE_DIGEST_5 = 0;
        try {
            com.yunke.whats4b.util.MD5Utils.MESSAGE_DIGEST_5 = java.security.MessageDigest.getInstance("MD5");
        } catch (Exception v0_2) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("MD5Utils MessageDigest caught > ").append(v0_2.toString()).toString(), v0_2);
        }
        return;
    }

    public MD5Utils()
    {
        return;
    }

    private static void appendHexPair(byte p2, StringBuffer p3)
    {
        char[] v0 = com.yunke.whats4b.util.MD5Utils.HEX_DIGITS;
        char v2_2 = v0[(p2 & 15)];
        p3.append(v0[((p2 & 240) >> 4)]);
        p3.append(v2_2);
        return;
    }

    private static String bufferToHex(byte[] p2)
    {
        return com.yunke.whats4b.util.MD5Utils.bufferToHex(p2, 0, p2.length);
    }

    private static String bufferToHex(byte[] p2, int p3, int p4)
    {
        StringBuffer v0_1 = new StringBuffer((p4 * 2));
        int v4_1 = (p4 + p3);
        while (p3 < v4_1) {
            com.yunke.whats4b.util.MD5Utils.appendHexPair(p2[p3], v0_1);
            p3++;
        }
        return v0_1.toString();
    }

    public static boolean compareFiles(java.io.File p2, java.io.File p3)
    {
        if (!p2.getAbsolutePath().equals(p3.getAbsolutePath())) {
            return android.text.TextUtils.equals(com.yunke.whats4b.util.MD5Utils.getFileMD5String(p2), com.yunke.whats4b.util.MD5Utils.getFileMD5String(p3));
        } else {
            return 1;
        }
    }

    public static String getDatabaseDirName(String p5)
    {
        try {
            String v1_3 = java.security.MessageDigest.getInstance("MD5");
            v1_3.update(p5.getBytes("UTF-8"));
            String v5_4 = v1_3.digest();
            String v1_2 = new StringBuffer("");
            int v2_0 = 0;
        } catch (String v5_2) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("MD5Utils getDatabaseDirName caught > ").append(v5_2.toString()).toString(), v5_2);
            return "";
        }
        while (v2_0 < v5_4.length) {
            String v3_1 = v5_4[v2_0];
            if (v3_1 < null) {
                v3_1 += 256;
            }
            if (v3_1 < 16) {
                v1_2.append("0");
            }
            v1_2.append(Integer.toHexString(v3_1));
            v2_0++;
        }
        return v1_2.toString();
    }

    public static String getFileMD5String(java.io.File p4)
    {
        if (p4.exists()) {
            java.io.FileInputStream v0_2 = new java.io.FileInputStream(p4);
            String v4_6 = new byte[1024];
            while(true) {
                int v1 = v0_2.read(v4_6);
                if (v1 <= 0) {
                    break;
                }
                com.yunke.whats4b.util.MD5Utils.MESSAGE_DIGEST_5.update(v4_6, 0, v1);
            }
            v0_2.close();
            return com.yunke.whats4b.util.MD5Utils.bufferToHex(com.yunke.whats4b.util.MD5Utils.MESSAGE_DIGEST_5.digest());
        } else {
            return "";
        }
    }

    public static String getFileMD5String(java.io.InputStream p4)
    {
        byte[] v0_1 = new byte[1024];
        while(true) {
            int v1 = p4.read(v0_1);
            if (v1 <= 0) {
                break;
            }
            com.yunke.whats4b.util.MD5Utils.MESSAGE_DIGEST_5.update(v0_1, 0, v1);
        }
        p4.close();
        return com.yunke.whats4b.util.MD5Utils.bufferToHex(com.yunke.whats4b.util.MD5Utils.MESSAGE_DIGEST_5.digest());
    }

    public static String md5(String p1)
    {
        try {
            java.security.MessageDigest v0_1 = java.security.MessageDigest.getInstance("MD5");
            v0_1.update(p1.getBytes());
            return com.yunke.whats4b.util.MD5Utils.toHexString(v0_1.digest());
        } catch (String v1_1) {
            v1_1.printStackTrace();
            return "";
        }
    }

    public static String toHexString(byte[] p4)
    {
        StringBuilder v0_1 = new StringBuilder((p4.length * 2));
        int v1_2 = 0;
        while (v1_2 < p4.length) {
            v0_1.append(com.yunke.whats4b.util.MD5Utils.HEX_DIGITS1[((p4[v1_2] & 240) >> 4)]);
            v0_1.append(com.yunke.whats4b.util.MD5Utils.HEX_DIGITS1[(p4[v1_2] & 15)]);
            v1_2++;
        }
        return v0_1.toString();
    }
}
