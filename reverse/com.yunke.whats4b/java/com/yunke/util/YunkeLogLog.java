package com.yunke.util;
 class YunkeLogLog {
    private static final String ENV_STORAGE_PATH = "";
    private static final int LOGCAT_LEVEL_DEBUG = 4;
    private static final int LOGCAT_LEVEL_ERR = 2;
    private static final int LOGCAT_LEVEL_FATAL = 1;
    private static final int LOGCAT_LEVEL_INFO = 6;
    private static final String[] LOGCAT_LEVEL_STR = None;
    private static final int LOGCAT_LEVEL_VER = 5;
    private static final int LOGCAT_LEVEL_WARN = 3;
    private static final long MAX_LOG_FILE_SIZE = 314572800;
    private static final long MAX_SINGLE_LOG_FILE_SIZE = 10485760;
    protected static final String TAG = "YunkeLog";
    private static final boolean YUNKE_LOG_DEBUG_ENABLED = False;
    protected static final String YUNKE_LOG_FILE = "yunke_log";
    protected static final String YUNKE_LOG_FILE_EXT = ".log";
    protected static final String YUNKE_LOG_FILE_NAME_TOEKN = "_";
    protected static final String YUNKE_LOG_PATH = "/yunke_log_encryt/self_log/";
    private static final int YUNKE_LOG_WAIT_NEXT_LOG_TIME = 100;
    public static final boolean YUNKE_SELF_LOG_ENABLED = True;
    private static int mCurLogFileIndex;
    private static Object mCurLogFileIndexLock;
    private static java.util.ArrayList mLogStr;
    private static Object mLogStrLock;
    private static com.yunke.util.YunkeLogLog$YunkeLogThread mYunkeLogThread;
    private static Object mYunkeLogThreadLock;

    static YunkeLogLog()
    {
        com.yunke.util.YunkeLogLog.ENV_STORAGE_PATH = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        com.yunke.util.YunkeLogLog.mYunkeLogThread = 0;
        com.yunke.util.YunkeLogLog.mYunkeLogThreadLock = new Object();
        com.yunke.util.YunkeLogLog.mLogStr = new java.util.ArrayList();
        com.yunke.util.YunkeLogLog.mLogStrLock = new Object();
        com.yunke.util.YunkeLogLog.mCurLogFileIndex = -1;
        com.yunke.util.YunkeLogLog.mCurLogFileIndexLock = new Object();
        String v3 = "E";
        String v5 = "D";
        com.yunke.util.YunkeLogLog.LOGCAT_LEVEL_STR = new String[] {"", "I"});
        return;
    }

    YunkeLogLog()
    {
        return;
    }

    static synthetic String access$000()
    {
        return com.yunke.util.YunkeLogLog.ENV_STORAGE_PATH;
    }

    static synthetic int access$100(boolean p0)
    {
        return com.yunke.util.YunkeLogLog.getCurLogFileIndex(p0);
    }

    static synthetic void access$200()
    {
        com.yunke.util.YunkeLogLog.destroyLogThread();
        return;
    }

    static synthetic boolean access$300()
    {
        return com.yunke.util.YunkeLogLog.hasLog();
    }

    static synthetic String access$400()
    {
        return com.yunke.util.YunkeLogLog.popLog();
    }

    static synthetic void access$500(boolean p0)
    {
        com.yunke.util.YunkeLogLog.resetCurLogFileIndex(p0);
        return;
    }

    static synthetic int access$600()
    {
        return com.yunke.util.YunkeLogLog.mCurLogFileIndex;
    }

    static void addLog(String p2, String p3, int p4)
    {
        com.yunke.util.YunkeLogLog.init();
        try {
            if ((p3 != null) && (p3.length() > 0)) {
                com.yunke.util.YunkeLogLog.mLogStr.add(com.yunke.util.YunkeLogLog.preprocessLog(p3, p2, p4));
            }
        } catch (String v2_1) {
            throw v2_1;
        }
        return;
    }

    private static void createLogPath()
    {
        java.io.File v0_1 = new java.io.File(new StringBuilder().append(com.yunke.util.YunkeLogLog.ENV_STORAGE_PATH).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).toString());
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return;
    }

    private static void createLogThread()
    {
        try {
            if (com.yunke.util.YunkeLogLog.mYunkeLogThread == null) {
                com.yunke.util.YunkeLogLog$YunkeLogThread v1_2 = new com.yunke.util.YunkeLogLog$YunkeLogThread();
                com.yunke.util.YunkeLogLog.mYunkeLogThread = v1_2;
                v1_2.start();
            }
        } catch (com.yunke.util.YunkeLogLog$YunkeLogThread v1_3) {
            throw v1_3;
        }
        return;
    }

    static void d(String p1, String p2)
    {
        android.util.Log.d(p1, new String(p2));
        com.yunke.util.YunkeLogLog.addLog(p1, p2, 4);
        return;
    }

    private static void deleteFile(String p1)
    {
        java.io.File v0_1 = new java.io.File(p1);
        if (v0_1.exists()) {
            v0_1.delete();
        }
        return;
    }

    private static void destroyLogThread()
    {
        try {
            com.yunke.util.YunkeLogLog.mYunkeLogThread = 0;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    static void e(String p1, String p2)
    {
        android.util.Log.e(p1, new String(p2));
        com.yunke.util.YunkeLogLog.addLog(p1, p2, 2);
        return;
    }

    static void e(String p2, String p3, Exception p4)
    {
        java.io.StringWriter v0_1 = new java.io.StringWriter();
        p4.printStackTrace(new java.io.PrintWriter(v0_1));
        android.util.Log.e(p2, new String(p3), p4);
        com.yunke.util.YunkeLogLog.addLog(p2, new StringBuilder().append(p3).append("\n").append(v0_1.toString()).toString(), 2);
        return;
    }

    private static String encrypt(String p2, String p3)
    {
        if ((android.text.TextUtils.isEmpty(p3)) || (!p3.equals("AES"))) {
            if (!android.text.TextUtils.isEmpty(p2)) {
                try {
                    return new StringBuilder().append(com.yunke.util.AES.getInstance().encrypt(new StringBuilder().append(p2).append("\r\n").toString().getBytes("UTF8"))).append("\r\n").toString();
                } catch (String v2_9) {
                    com.yunke.util.YunkeLogLog.e("YunkeLog", "encrypt caught exception.", v2_9);
                    return new StringBuilder().append("encrypt caught exception. ").append(v2_9.toString()).append("\r\n").toString();
                }
            } else {
                return "\r\n";
            }
        } else {
            return new StringBuilder().append(p2).append("\r\n").toString();
        }
    }

    private static int getCurLogFileIndex(boolean p0)
    {
        if (p0 != 0) {
            com.yunke.util.YunkeLogLog.mCurLogFileIndex = (com.yunke.util.YunkeLogLog.mCurLogFileIndex + 1);
        }
        return com.yunke.util.YunkeLogLog.mCurLogFileIndex;
    }

    private static long getFileSize(String p2)
    {
        long v0_1 = new java.io.File(p2);
        if (!v0_1.exists()) {
            android.util.Log.e("YunkeLog", new StringBuilder().append("YunkeLog.getFileSize: file ").append(p2).append(" does not exits.").toString());
            return 0;
        } else {
            long v0_5;
            if (!v0_1.isDirectory()) {
                v0_5 = v0_1.length();
            } else {
                v0_5 = -1;
            }
            return v0_5;
        }
    }

    private static int getLogFileIndex(String p3)
    {
        int v3_3 = p3.split("_");
        try {
            if ((v3_3 != 0) && (v3_3.length >= 2)) {
                return new Integer(v3_3[(v3_3.length - 1)]).intValue();
            } else {
                return 10000;
            }
        } catch (Exception) {
            return 10000;
        }
    }

    private static String getTimeString()
    {
        String v0_0 = java.util.Calendar.getInstance();
        return new StringBuilder().append("").append(v0_0.get(1)).append("-").append((v0_0.get(2) + 1)).append("-").append(v0_0.get(5)).append(" ").append(v0_0.get(11)).append(":").append(v0_0.get(12)).append(":").append(v0_0.get(13)).toString();
    }

    protected static String getYunkeLogPath()
    {
        String v0_0 = com.yunke.util.YunkeLog.getmYunkeLogHead();
        if (!v0_0.startsWith("/")) {
            v0_0 = new StringBuilder().append("/").append(v0_0).toString();
        }
        if (!v0_0.endsWith("/")) {
            v0_0 = new StringBuilder().append(v0_0).append("/").toString();
        }
        return new StringBuilder().append(v0_0).append("self_log/").toString();
    }

    private static boolean hasLog()
    {
        try {
            int v1_2;
            if (com.yunke.util.YunkeLogLog.mLogStr.size() <= 0) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
        } catch (int v1_3) {
            throw v1_3;
        }
        return v1_2;
    }

    static void i(String p1, String p2)
    {
        android.util.Log.i(p1, new String(p2));
        com.yunke.util.YunkeLogLog.addLog(p1, p2, 6);
        return;
    }

    private static void init()
    {
        com.yunke.util.YunkeLogLog.createLogPath();
        com.yunke.util.YunkeLogLog.resetCurLogFileIndex(0);
        com.yunke.util.YunkeLogLog.createLogThread();
        return;
    }

    private static String popLog()
    {
        try {
            String v1_0 = "";
        } catch (String v1_1) {
            throw v1_1;
        }
        if (com.yunke.util.YunkeLogLog.mLogStr.size() > 0) {
            v1_0 = ((String) com.yunke.util.YunkeLogLog.mLogStr.remove(0));
        }
        return v1_0;
    }

    private static String preprocessLog(String p2, String p3, int p4)
    {
        return new StringBuilder().append(com.yunke.util.YunkeLogLog.getTimeString()).append(" ").append(com.yunke.util.YunkeLogLog.LOGCAT_LEVEL_STR[p4]).append("/").append(p3).append(": ").append(p2).toString();
    }

    private static int removeEarlyLogFile()
    {
        int v0_0 = com.yunke.util.YunkeLogLog.ENV_STORAGE_PATH;
        if (!v0_0.endsWith("/")) {
            v0_0 = new StringBuilder().append(v0_0).append("/").toString();
        }
        int v0_6 = new java.io.File(new StringBuilder().append(v0_0).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).toString()).listFiles();
        if ((v0_6 != 0) && (v0_6.length != 0)) {
            int v3_0 = -1;
            int v4 = 2147483647;
            String v5_0 = v0_6.length;
            int v6_0 = 0;
            while (v6_0 < v5_0) {
                int v7_1 = v0_6[v6_0].getName();
                if ((v7_1 != 0) && (v7_1.length() != 0)) {
                    String v8_6 = v7_1.length();
                    if (v8_6 > 4) {
                        int v7_3 = com.yunke.util.YunkeLogLog.getLogFileIndex(v7_1.substring(0, (v8_6 - 4)));
                        if (v7_3 > v3_0) {
                            v3_0 = v7_3;
                        }
                        if (v7_3 < v4) {
                            v4 = v7_3;
                        }
                    }
                }
                v6_0++;
            }
            int v0_8 = ((v3_0 - v4) + 1);
            if (com.yunke.util.YunkeLogLog.getFileSize(new StringBuilder().append(com.yunke.util.YunkeLogLog.ENV_STORAGE_PATH).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).append("yunke_log").append("_").append(v3_0).append(".log").toString()) >= 10485760) {
                v3_0++;
            }
            android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: num=").append(v0_8).append(" max_index=").append(v3_0).append(" min_index=").append(v4).toString());
            if (v0_8 > 30) {
                int v0_11 = ((v0_8 - 30) + v4);
                while (v4 < v0_11) {
                    String v1_6 = new StringBuilder().append(com.yunke.util.YunkeLogLog.ENV_STORAGE_PATH).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).append("yunke_log").append("_").append(v4).append(".log").toString();
                    android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: remove ").append(v1_6).toString());
                    com.yunke.util.YunkeLogLog.deleteFile(v1_6);
                    v4++;
                }
            }
            return v3_0;
        } else {
            android.util.Log.d("YunkeLog", "YunkeLog.removeEarlyLogFile: no log");
            return 0;
        }
    }

    private static void resetCurLogFileIndex(boolean p4)
    {
        if (p4 == 0) {
            int v4_1 = com.yunke.util.YunkeLogLog.mCurLogFileIndex;
            if ((v4_1 < 0) || (((long) v4_1) >= 30)) {
                com.yunke.util.YunkeLogLog.mCurLogFileIndex = com.yunke.util.YunkeLogLog.removeEarlyLogFile();
            }
        } else {
            com.yunke.util.YunkeLogLog.mCurLogFileIndex = com.yunke.util.YunkeLogLog.removeEarlyLogFile();
        }
        return;
    }

    static void v(String p1, String p2)
    {
        android.util.Log.v(p1, new String(p2));
        com.yunke.util.YunkeLogLog.addLog(p1, p2, 5);
        return;
    }

    static void w(String p1, String p2)
    {
        android.util.Log.w(p1, new String(p2));
        com.yunke.util.YunkeLogLog.addLog(p1, p2, 3);
        return;
    }

    static void wtf(String p1, String p2)
    {
        android.util.Log.wtf(p1, new String(p2));
        com.yunke.util.YunkeLogLog.addLog(p1, p2, 1);
        return;
    }

    protected String getClassName()
    {
        return "YunkeLog";
    }
}
