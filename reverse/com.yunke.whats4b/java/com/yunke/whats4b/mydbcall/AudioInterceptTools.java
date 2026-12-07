package com.yunke.whats4b.mydbcall;
public class AudioInterceptTools {

    public AudioInterceptTools()
    {
        return;
    }

    public static int getDigNumber(int p2)
    {
        Object[] v0_1 = new Object[1];
        v0_1[0] = Integer.valueOf(p2);
        return String.format("%d", v0_1).length();
    }

    public static String getDigtalStr(int p3, int p4)
    {
        StringBuffer v0_0 = com.yunke.whats4b.mydbcall.AudioInterceptTools.getDigNumber(p3);
        int v1 = 0;
        if (v0_0 >= p4) {
            Object[] v4_3 = new Object[1];
            v4_3[0] = Integer.valueOf(p3);
            return String.format("%d", v4_3);
        } else {
            Object[] v4_1 = (p4 - v0_0);
            StringBuffer v0_2 = new StringBuffer();
            while (v1 < v4_1) {
                v0_2.append("0");
                v1++;
            }
            v0_2.append(p3);
            return v0_2.toString();
        }
    }

    public static long getFileSize(String p2)
    {
        long v0_1 = new java.io.File(p2);
        if ((!v0_1.exists()) || (!v0_1.isFile())) {
            return -1;
        } else {
            return v0_1.length();
        }
    }

    static String getUploadFile(String p2)
    {
        return new StringBuilder().append(p2.replaceAll(".zip", "")).append("_upload.zip").toString();
    }
}
