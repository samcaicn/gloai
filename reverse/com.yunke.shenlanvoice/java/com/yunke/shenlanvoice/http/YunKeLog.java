package com.yunke.shenlanvoice.http;
public class YunKeLog {
    private static long MAX_FOLDER_SIZE = 0;
    public static String MESSAGEPATH = "";
    private static int chunkSize = 0;
    public static String customTagPrefix = "";
    public static String sdPath;

    static YunKeLog()
    {
        com.yunke.shenlanvoice.http.YunKeLog.sdPath = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        com.yunke.shenlanvoice.http.YunKeLog.MESSAGEPATH = "/Android/yunke/com.yunke.info/yunke_voice/";
        com.yunke.shenlanvoice.http.YunKeLog.MAX_FOLDER_SIZE = 83886080;
        com.yunke.shenlanvoice.http.YunKeLog.chunkSize = 1000;
        return;
    }

    private YunKeLog()
    {
        return;
    }

    public static varargs void e(String[] p4)
    {
        try {
            String v1_3 = com.yunke.shenlanvoice.http.YunKeLog.generateTag(com.yunke.shenlanvoice.http.YunKeLog.getCallerStackTraceElement());
            Exception v4_4 = new StringBuilder().append("\n").append(v1_3).append("\n").append(com.yunke.shenlanvoice.Utils.DateUtils.getCurrentTime()).append(":\n").append(java.util.Arrays.toString(p4)).append("\n").toString();
            android.util.Log.e(v1_3, v4_4);
            com.yunke.shenlanvoice.http.YunKeLog.writeSystemCallLog(v4_4, new StringBuilder().append(com.yunke.shenlanvoice.http.YunKeLog.sdPath).append(com.yunke.shenlanvoice.http.YunKeLog.MESSAGEPATH).toString());
        } catch (Exception v4_5) {
            v4_5.printStackTrace();
        }
        return;
    }

    public static String generateTag(StackTraceElement p4)
    {
        StringBuilder v0_0 = p4.getClassName();
        String v1_0 = new Object[3];
        v1_0[0] = v0_0.substring((v0_0.lastIndexOf(".") + 1));
        v1_0[1] = p4.getMethodName();
        v1_0[2] = Integer.valueOf(p4.getLineNumber());
        String v4_4 = String.format("%s.%s(Line:%d)", v1_0);
        if (!android.text.TextUtils.isEmpty(com.yunke.shenlanvoice.http.YunKeLog.customTagPrefix)) {
            v4_4 = new StringBuilder().append(com.yunke.shenlanvoice.http.YunKeLog.customTagPrefix).append(":").append(v4_4).toString();
        }
        return v4_4;
    }

    public static StackTraceElement getCallerStackTraceElement()
    {
        return Thread.currentThread().getStackTrace()[4];
    }

    private static long getFolderSize(java.io.File p5)
    {
        java.io.File[] v5_1 = p5.listFiles();
        long v0 = 0;
        if (v5_1 != null) {
            int v2 = 0;
            while (v2 < v5_1.length) {
                long v3_2 = v5_1[v2];
                if (v3_2.isFile()) {
                    v0 += v3_2.length();
                }
                v2++;
            }
        }
        return v0;
    }

    private static java.io.File getOldestFile(java.io.File p7)
    {
        java.io.File v1;
        java.io.File[] v7_1 = p7.listFiles();
        if ((v7_1 == null) || (v7_1.length <= 0)) {
            v1 = 0;
        } else {
            int v0_0 = 0;
            v1 = v7_1[0];
            while (v0_0 < v7_1.length) {
                java.io.File v2_0 = v7_1[v0_0];
                if (v2_0.lastModified() < v1.lastModified()) {
                    v1 = v2_0;
                }
                v0_0++;
            }
        }
        return v1;
    }

    public static boolean isDebuggable()
    {
        return 0;
    }

    public static void writeSystemCallLog(String p2, String p3)
    {
        com.yunke.shenlanvoice.http.YunKeLog.writeVoiceCallLog(p2, p3, new StringBuilder().append(com.yunke.shenlanvoice.Utils.DateUtils.getCurrentYMDTime()).append("_voicelog.txt").toString());
        return;
    }

    public static void writeVoiceCallLog(String p5, String p6, String p7)
    {
        try {
            java.io.File v1_1 = new java.io.File(p6);
        } catch (java.io.File v5_7) {
            v5_7.printStackTrace();
            return;
        }
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        long v2_5 = new java.io.File(p6, p7);
        if (!v2_5.exists()) {
            v2_5.createNewFile();
        }
        try {
            Throwable v6_3 = new java.io.FileOutputStream(v2_5, 1);
            try {
                long v2_1 = new java.io.BufferedWriter(new java.io.OutputStreamWriter(v6_3));
                java.io.File v5_1 = p5.getBytes("UTF-8");
                int v7_4 = 0;
            } catch (java.io.File v5_2) {
                try {
                    v6_3.close();
                } catch (Throwable v6_4) {
                    v5_2.addSuppressed(v6_4);
                }
                throw v5_2;
            }
            while (v7_4 < v5_1.length) {
                int v3_2 = Math.min(com.yunke.shenlanvoice.http.YunKeLog.chunkSize, (v5_1.length - v7_4));
                v2_1.write(new String(v5_1, v7_4, v3_2, "UTF-8"));
                v7_4 += v3_2;
            }
            v2_1.close();
            v6_3.close();
            if (com.yunke.shenlanvoice.http.YunKeLog.getFolderSize(v1_1) <= com.yunke.shenlanvoice.http.YunKeLog.MAX_FOLDER_SIZE) {
                return;
            } else {
                java.io.File v5_6 = com.yunke.shenlanvoice.http.YunKeLog.getOldestFile(v1_1);
                if (v5_6 == null) {
                    return;
                } else {
                    v5_6.delete();
                    return;
                }
            }
        } catch (java.io.File v5_3) {
            v5_3.printStackTrace();
        }
    }
}
