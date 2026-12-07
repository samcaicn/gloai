package com.yunke.shenlanvoice.Utils;
public class MD5Utills {
    protected static char[] HEX_DIGITS;
    protected static java.security.MessageDigest MESSAGE_DIGEST_5;

    static MD5Utills()
    {
        String v0_1 = new char[16];
        v0_1 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
        com.yunke.shenlanvoice.Utils.MD5Utills.HEX_DIGITS = v0_1;
        com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5 = 0;
        try {
            com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5 = java.security.MessageDigest.getInstance("MD5");
        } catch (String v0_2) {
            String[] v1_1 = new String[2];
            v1_1[0] = new StringBuilder().append("MD5Utils MessageDigest caught > ").append(v0_2).toString();
            v1_1[1] = v0_2.getMessage();
            com.yunke.shenlanvoice.http.YunKeLog.e(v1_1);
        }
        return;
    }

    public MD5Utills()
    {
        return;
    }

    private static void appendHexPair(byte p2, StringBuffer p3)
    {
        char[] v0 = com.yunke.shenlanvoice.Utils.MD5Utills.HEX_DIGITS;
        char v2_2 = v0[(p2 & 15)];
        p3.append(v0[((p2 & 240) >> 4)]);
        p3.append(v2_2);
        return;
    }

    private static String bufferToHex(byte[] p2)
    {
        return com.yunke.shenlanvoice.Utils.MD5Utills.bufferToHex(p2, 0, p2.length);
    }

    private static String bufferToHex(byte[] p2, int p3, int p4)
    {
        StringBuffer v0_1 = new StringBuffer((p4 * 2));
        int v4_1 = (p4 + p3);
        while (p3 < v4_1) {
            com.yunke.shenlanvoice.Utils.MD5Utills.appendHexPair(p2[p3], v0_1);
            p3++;
        }
        return v0_1.toString();
    }

    public static boolean compareFiles(java.io.File p2, java.io.File p3)
    {
        if (!p2.getAbsolutePath().equals(p3.getAbsolutePath())) {
            return android.text.TextUtils.equals(com.yunke.shenlanvoice.Utils.MD5Utills.getFileMD5String(p2), com.yunke.shenlanvoice.Utils.MD5Utills.getFileMD5String(p3));
        } else {
            return 1;
        }
    }

    public static String getDatabaseDirName(String p4)
    {
        try {
            StringBuffer v0_2 = java.security.MessageDigest.getInstance("MD5");
            v0_2.update(p4.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            String v4_4 = v0_2.digest();
            StringBuffer v0_1 = new StringBuffer();
            int v1_0 = 0;
        } catch (Exception) {
            return "";
        }
        while (v1_0 < v4_4.length) {
            String v2_1 = v4_4[v1_0];
            if (v2_1 < null) {
                v2_1 += 256;
            }
            if (v2_1 < 16) {
                v0_1.append("0");
            }
            v0_1.append(Integer.toHexString(v2_1));
            v1_0++;
        }
        return v0_1.toString();
    }

    public static String getFileMD5String(java.io.File p4)
    {
        if ((p4.exists()) && (!p4.isDirectory())) {
            try {
                java.io.FileInputStream v0_3 = new java.io.FileInputStream(p4);
                String v4_7 = new byte[1024];
            } catch (String v4_1) {
                v4_1.printStackTrace();
                return com.yunke.shenlanvoice.Utils.MD5Utills.bufferToHex(com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5.digest());
            }
            while(true) {
                int v1 = v0_3.read(v4_7);
                if (v1 <= 0) {
                    break;
                }
                com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5.update(v4_7, 0, v1);
            }
            v0_3.close();
            return com.yunke.shenlanvoice.Utils.MD5Utills.bufferToHex(com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5.digest());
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
            com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5.update(v0_1, 0, v1);
        }
        p4.close();
        return com.yunke.shenlanvoice.Utils.MD5Utills.bufferToHex(com.yunke.shenlanvoice.Utils.MD5Utills.MESSAGE_DIGEST_5.digest());
    }

    public static String getMd5Value(String p4)
    {
        try {
            byte[] v0_1 = java.security.MessageDigest.getInstance("MD5");
            v0_1.update(p4.getBytes());
            String v4_6 = new StringBuffer();
            byte[] v0_2 = v0_1.digest();
            int v1 = 0;
        } catch (String v4_2) {
            v4_2.printStackTrace();
            return "";
        }
        while (v1 < v0_2.length) {
            String v2_1 = v0_2[v1];
            if (v2_1 < null) {
                v2_1 += 256;
            }
            if (v2_1 < 16) {
                v4_6.append("0");
            }
            v4_6.append(Integer.toHexString(v2_1));
            v1++;
        }
        return v4_6.toString();
    }
}
