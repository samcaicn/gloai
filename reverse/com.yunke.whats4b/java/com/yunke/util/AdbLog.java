package com.yunke.util;
public class AdbLog {
    private static final String ENV_STORAGE_PATH = "";
    private static final int LOGCAT_LEVEL_DEBUG = 4;
    private static final int LOGCAT_LEVEL_ERR = 2;
    private static final int LOGCAT_LEVEL_FATAL = 1;
    private static final int LOGCAT_LEVEL_INFO = 6;
    private static final String[] LOGCAT_LEVEL_STR = None;
    private static final int LOGCAT_LEVEL_VER = 5;
    private static final int LOGCAT_LEVEL_WARN = 3;
    private static final long MAX_LOG_FILE_SIZE = 209715200;
    private static final long MAX_SINGLE_LOG_FILE_SIZE = 10485760;
    private static final String TAG = "YunkeLog";
    private static final boolean YUNKE_LOG_DEBUG_ENABLED = False;
    public static boolean YUNKE_LOG_ENABLED = True;
    private static final String YUNKE_LOG_FILE = "yunke_adb_log";
    private static final String YUNKE_LOG_FILE_EXT = ".log";
    private static final String YUNKE_LOG_FILE_NAME_TOEKN = "_";
    public static final String YUNKE_LOG_PATH = "/yunke_log/adb_log/";
    private static final int YUNKE_LOG_WAIT_NEXT_LOG_TIME = 500;
    public static boolean YUNKE_SELF_LOG_ENABLED = True;
    private static int mCurLogFileIndex;
    private static Object mCurLogFileIndexLock;
    private static java.util.ArrayList mLogStr;
    private static Object mLogStrLock;
    private static com.yunke.util.AdbLog$YunkeLogThread mYunkeLogThread;
    private static Object mYunkeLogThreadLock;

    static AdbLog()
    {
        com.yunke.util.AdbLog.ENV_STORAGE_PATH = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        com.yunke.util.AdbLog.mYunkeLogThread = 0;
        com.yunke.util.AdbLog.mYunkeLogThreadLock = new Object();
        com.yunke.util.AdbLog.mLogStr = new java.util.ArrayList();
        com.yunke.util.AdbLog.mLogStrLock = new Object();
        com.yunke.util.AdbLog.mCurLogFileIndex = -1;
        com.yunke.util.AdbLog.mCurLogFileIndexLock = new Object();
        String v3 = "E";
        String v5 = "D";
        com.yunke.util.AdbLog.LOGCAT_LEVEL_STR = new String[] {"", "I"});
        return;
    }

    public AdbLog()
    {
        return;
    }

    static synthetic String access$000()
    {
        return com.yunke.util.AdbLog.ENV_STORAGE_PATH;
    }

    static synthetic int access$100(boolean p0)
    {
        return com.yunke.util.AdbLog.getCurLogFileIndex(p0);
    }

    static synthetic void access$200()
    {
        com.yunke.util.AdbLog.destroyLogThread();
        return;
    }

    static synthetic void access$300(boolean p0)
    {
        com.yunke.util.AdbLog.resetCurLogFileIndex(p0);
        return;
    }

    static synthetic int access$400()
    {
        return com.yunke.util.AdbLog.mCurLogFileIndex;
    }

    private static void addLog(String p2, String p3, int p4)
    {
        if (com.yunke.util.AdbLog.YUNKE_SELF_LOG_ENABLED) {
            com.yunke.util.AdbLog.init();
            try {
                if ((p3 != null) && (p3.length() > 0)) {
                    com.yunke.util.AdbLog.mLogStr.add(com.yunke.util.AdbLog.preprocessLog(p3, p2, p4));
                }
            } catch (String v2_1) {
                throw v2_1;
            }
            return;
        } else {
            return;
        }
    }

    private static void createLogPath()
    {
        java.io.File v0_1 = new java.io.File(new StringBuilder().append(com.yunke.util.AdbLog.ENV_STORAGE_PATH).append("/yunke_log/adb_log/").toString());
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return;
    }

    private static void createLogThread()
    {
        try {
            if (com.yunke.util.AdbLog.mYunkeLogThread == null) {
                android.util.Log.v("YunkeLog", "YunkeLog.createLogThread");
                com.yunke.util.AdbLog$YunkeLogThread v1_4 = new com.yunke.util.AdbLog$YunkeLogThread();
                com.yunke.util.AdbLog.mYunkeLogThread = v1_4;
                v1_4.start();
            }
        } catch (com.yunke.util.AdbLog$YunkeLogThread v1_1) {
            throw v1_1;
        }
        return;
    }

    public static void d(String p1, String p2)
    {
        if (com.yunke.util.AdbLog.YUNKE_LOG_ENABLED) {
            android.util.Log.d(p1, p2);
            com.yunke.util.AdbLog.addLog(p1, p2, 4);
            return;
        } else {
            return;
        }
    }

    private static void deleteFile(String p2)
    {
        try {
            String v0_1 = new java.io.File(p2);
        } catch (Exception v2_2) {
            android.util.Log.e("YunkeLog", "YunkeLog.deleteFile: caught exception -> ", v2_2);
            return;
        }
        if (!v0_1.exists()) {
            return;
        } else {
            v0_1.delete();
            return;
        }
    }

    private static void destroyLogThread()
    {
        try {
            com.yunke.util.AdbLog.mYunkeLogThread = 0;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public static void e(String p1, String p2)
    {
        if (com.yunke.util.AdbLog.YUNKE_LOG_ENABLED) {
            android.util.Log.e(p1, p2);
            com.yunke.util.AdbLog.addLog(p1, p2, 2);
            return;
        } else {
            return;
        }
    }

    private static int getCurLogFileIndex(boolean p1)
    {
        try {
            if (p1 != null) {
                com.yunke.util.AdbLog.mCurLogFileIndex = (com.yunke.util.AdbLog.mCurLogFileIndex + 1);
            }
        } catch (Throwable v1_4) {
            throw v1_4;
        }
        return com.yunke.util.AdbLog.mCurLogFileIndex;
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

    public static boolean hasLog()
    {
        try {
            int v1_2;
            if (com.yunke.util.AdbLog.mLogStr.size() <= 0) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
        } catch (int v1_3) {
            throw v1_3;
        }
        return v1_2;
    }

    public static void i(String p1, String p2)
    {
        if (com.yunke.util.AdbLog.YUNKE_LOG_ENABLED) {
            android.util.Log.i(p1, p2);
            com.yunke.util.AdbLog.addLog(p1, p2, 6);
            return;
        } else {
            return;
        }
    }

    private static void init()
    {
        com.yunke.util.AdbLog.createLogPath();
        com.yunke.util.AdbLog.resetCurLogFileIndex(0);
        com.yunke.util.AdbLog.createLogThread();
        return;
    }

    public static String popLog()
    {
        try {
            String v1_0 = "";
        } catch (String v1_1) {
            throw v1_1;
        }
        if (com.yunke.util.AdbLog.mLogStr.size() > 0) {
            v1_0 = ((String) com.yunke.util.AdbLog.mLogStr.remove(0));
        }
        return v1_0;
    }

    private static String preprocessLog(String p2, String p3, int p4)
    {
        return new StringBuilder().append(com.yunke.util.AdbLog.getTimeString()).append(" ").append(com.yunke.util.AdbLog.LOGCAT_LEVEL_STR[p4]).append("/").append(p3).append(": ").append(p2).toString();
    }

    private static int removeEarlyLogFile()
    {
        int v0_3 = new java.io.File(new StringBuilder().append(com.yunke.util.AdbLog.ENV_STORAGE_PATH).append("/yunke_log/adb_log/").toString()).listFiles();
        if ((v0_3 != 0) && (v0_3.length != 0)) {
            int v4_0 = -1;
            int v5 = 2147483647;
            String v6_0 = v0_3.length;
            int v7_0 = 0;
            while (v7_0 < v6_0) {
                int v8_1 = v0_3[v7_0].getName();
                if ((v8_1 != 0) && (v8_1.length() != 0)) {
                    String v9_3 = v8_1.length();
                    if (v9_3 > 4) {
                        int v8_3 = com.yunke.util.AdbLog.getLogFileIndex(v8_1.substring(0, (v9_3 - 4)));
                        if (v8_3 > v4_0) {
                            v4_0 = v8_3;
                        }
                        if (v8_3 < v5) {
                            v5 = v8_3;
                        }
                    }
                }
                v7_0++;
            }
            int v0_5 = ((v4_0 - v5) + 1);
            if (com.yunke.util.AdbLog.getFileSize(new StringBuilder().append(com.yunke.util.AdbLog.ENV_STORAGE_PATH).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(v4_0).append(".log").toString()) >= 10485760) {
                v4_0++;
            }
            android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: num=").append(v0_5).append(" max_index=").append(v4_0).append(" min_index=").append(v5).toString());
            if (v0_5 > 20) {
                int v0_7 = ((v0_5 - 20) + v5);
                while (v5 < v0_7) {
                    String v1_25 = new StringBuilder().append(com.yunke.util.AdbLog.ENV_STORAGE_PATH).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(v5).append(".log").toString();
                    android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: remove ").append(v1_25).toString());
                    com.yunke.util.AdbLog.deleteFile(v1_25);
                    v5++;
                }
            }
            return v4_0;
        } else {
            android.util.Log.d("YunkeLog", "YunkeLog.removeEarlyLogFile: no log");
            return 0;
        }
    }

    private static void resetCurLogFileIndex(boolean p5)
    {
        try {
            if (p5 == 0) {
                int v5_3 = com.yunke.util.AdbLog.mCurLogFileIndex;
                if ((v5_3 < 0) || (((long) v5_3) >= 20)) {
                    com.yunke.util.AdbLog.mCurLogFileIndex = com.yunke.util.AdbLog.removeEarlyLogFile();
                }
            } else {
                com.yunke.util.AdbLog.mCurLogFileIndex = com.yunke.util.AdbLog.removeEarlyLogFile();
            }
        } catch (int v5_2) {
            throw v5_2;
        }
        return;
    }

    public static void v(String p1, String p2)
    {
        if (com.yunke.util.AdbLog.YUNKE_LOG_ENABLED) {
            android.util.Log.v(p1, p2);
            com.yunke.util.AdbLog.addLog(p1, p2, 5);
            return;
        } else {
            return;
        }
    }

    public static void w(String p1, String p2)
    {
        if (com.yunke.util.AdbLog.YUNKE_LOG_ENABLED) {
            android.util.Log.w(p1, p2);
            com.yunke.util.AdbLog.addLog(p1, p2, 3);
            return;
        } else {
            return;
        }
    }

    public static void wtf(String p1, String p2)
    {
        if (com.yunke.util.AdbLog.YUNKE_LOG_ENABLED) {
            android.util.Log.wtf(p1, p2);
            com.yunke.util.AdbLog.addLog(p1, p2, 1);
            return;
        } else {
            return;
        }
    }
}
