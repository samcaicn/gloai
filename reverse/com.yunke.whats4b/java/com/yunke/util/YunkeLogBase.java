package com.yunke.util;
abstract class YunkeLogBase {
    private static final int DELETE_FILE_CAUGHT_EXCEPTION = 2;
    private static final int DELETE_FILE_NOT_EXIST = 1;
    private static final int DELETE_FILE_OK = 0;
    private static final String ENV_STORAGE_PATH = "";
    private static final int LOGCAT_LEVEL_DEBUG = 4;
    private static final int LOGCAT_LEVEL_ERR = 2;
    private static final int LOGCAT_LEVEL_FATAL = 1;
    private static final int LOGCAT_LEVEL_INFO = 6;
    private static final String[] LOGCAT_LEVEL_STR = None;
    private static final int LOGCAT_LEVEL_VER = 5;
    private static final int LOGCAT_LEVEL_WARN = 3;
    private static final String LOG_TAG_MYDB_CALL = "MyDBCall";
    private static final String LOG_TAG_REUPLOAD = "Reupload";
    private static final long MAX_LOG_FILE_SIZE = 314572800;
    private static final long MAX_SINGLE_LOG_FILE_SIZE = 10485760;
    protected static final String TAG = "YunkeLog";
    private static final boolean YUNKE_LOG_DEBUG_ENABLED = False;
    public static final boolean YUNKE_LOG_ENABLED = True;
    protected static final String YUNKE_LOG_FILE = "yunke_log";
    protected static final String YUNKE_LOG_FILE_EXT = ".log";
    protected static final String YUNKE_LOG_FILE_NAME_TOEKN = "_";
    private static final int YUNKE_LOG_WAIT_NEXT_LOG_TIME = 100;
    private long mCurLogFileIndex;
    private Object mCurLogFileIndexLock;
    private java.util.ArrayList mLogStr;
    private Object mLogStrLock;
    private com.yunke.util.YunkeLogBase$YunkeLogThread mYunkeLogThread;
    private Object mYunkeLogThreadLock;

    static YunkeLogBase()
    {
        com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        String v3 = "E";
        String v5 = "D";
        com.yunke.util.YunkeLogBase.LOGCAT_LEVEL_STR = new String[] {"", "I"});
        return;
    }

    YunkeLogBase()
    {
        this.mYunkeLogThread = 0;
        this.mYunkeLogThreadLock = new Object();
        this.mLogStr = new java.util.ArrayList();
        this.mLogStrLock = new Object();
        this.mCurLogFileIndex = -1;
        this.mCurLogFileIndexLock = new Object();
        return;
    }

    static synthetic String access$000()
    {
        return com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH;
    }

    static synthetic long access$100(com.yunke.util.YunkeLogBase p0, boolean p1)
    {
        return p0.getCurLogFileIndex(p1);
    }

    static synthetic void access$200(com.yunke.util.YunkeLogBase p0)
    {
        p0.destroyLogThread();
        return;
    }

    static synthetic boolean access$300(com.yunke.util.YunkeLogBase p0)
    {
        return p0.hasLog();
    }

    static synthetic String access$400(com.yunke.util.YunkeLogBase p0)
    {
        return p0.popLog();
    }

    static synthetic void access$500(com.yunke.util.YunkeLogBase p0)
    {
        p0.removeEarlyLogFile();
        return;
    }

    static synthetic long access$600(com.yunke.util.YunkeLogBase p2)
    {
        return p2.mCurLogFileIndex;
    }

    private void addLog(String p3, String p4, int p5)
    {
        this.init();
        try {
            if ((p4 != null) && (p4.length() > 0)) {
                this.mLogStr.add(this.preprocessLog(p4, p3, p5));
            }
        } catch (String v3_1) {
            throw v3_1;
        }
        return;
    }

    private void callAddLog(String p1, String p2, int p3)
    {
        this.addLog(p1, p2, p3);
        return;
    }

    private void createLogPath()
    {
        boolean v1_5 = com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH;
        com.yunke.util.YunkeLogLog.v("YunkeLog", new StringBuilder().append("YunkeLogBase.createLogPath: ").append(v1_5).append(this.getYunkeLogPath()).toString());
        java.io.File v0_5 = new java.io.File(new StringBuilder().append(v1_5).append(this.getYunkeLogPath()).toString());
        if (!v0_5.exists()) {
            v0_5.mkdirs();
        }
        return;
    }

    private void createLogThread()
    {
        try {
            if (this.mYunkeLogThread == null) {
                com.yunke.util.YunkeLogBase$YunkeLogThread v1_2 = new com.yunke.util.YunkeLogBase$YunkeLogThread(this);
                this.mYunkeLogThread = v1_2;
                v1_2.start();
            }
        } catch (com.yunke.util.YunkeLogBase$YunkeLogThread v1_3) {
            throw v1_3;
        }
        return;
    }

    private int deleteFile(String p3)
    {
        try {
            String v0_1 = new java.io.File(p3);
        } catch (int v3_4) {
            com.yunke.util.YunkeLogLog.e("YunkeLog", "YunkeLog.deleteFile: caught exception -> ", v3_4);
            return 2;
        }
        if (!v0_1.exists()) {
            return 1;
        } else {
            v0_1.delete();
            return 0;
        }
    }

    private void destroyLogThread()
    {
        try {
            this.mYunkeLogThread = 0;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private String encrypt(String p3, String p4)
    {
        if ((android.text.TextUtils.isEmpty(p4)) || (!p4.equals("AES"))) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                try {
                    return new StringBuilder().append(com.yunke.util.AES.getInstance().encrypt(p3.getBytes("UTF8"))).append("\r\n").toString();
                } catch (String v3_6) {
                    com.yunke.util.YunkeLogLog.e("YunkeLog", "encrypt caught exception.", v3_6);
                    return new StringBuilder().append("encrypt caught exception. ").append(v3_6.toString()).append("\r\n").toString();
                }
            } else {
                return "\r\n";
            }
        } else {
            return new StringBuilder().append(p3).append("\r\n").toString();
        }
    }

    private long getCurLogFileIndex(boolean p6)
    {
        try {
            if (p6 != null) {
                this.mCurLogFileIndex = (this.mCurLogFileIndex + 1);
            }
        } catch (Throwable v6_1) {
            throw v6_1;
        }
        return this.mCurLogFileIndex;
    }

    private long getCurMaxLogFileIndex()
    {
        long v0_2 = new java.io.File(new StringBuilder().append(com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH).append(this.getYunkeLogPath()).toString()).listFiles();
        if ((v0_2 != 0) && (v0_2.length != 0)) {
            long v1_3 = -1;
            int v3 = v0_2.length;
            int v5 = 0;
            while (v5 < v3) {
                long v6_1 = v0_2[v5].getName();
                if ((v6_1 != 0) && (v6_1.length() != 0)) {
                    int v7_1 = v6_1.length();
                    if (v7_1 > 4) {
                        long v6_3 = this.getLogFileIndex(v6_1.substring(0, (v7_1 - 4)));
                        if (v6_3 > v1_3) {
                            v1_3 = v6_3;
                        }
                    }
                }
                v5++;
            }
            return v1_3;
        } else {
            com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.getCurMaxLogFileIndex: no log ").append(this.getYunkeLogPath()).toString());
            return 0;
        }
    }

    private long getFileSize(String p4)
    {
        java.io.File v0_1 = new java.io.File(p4);
        long v1 = 0;
        if ((v0_1.exists()) && (!v0_1.isDirectory())) {
            v1 = v0_1.length();
        }
        return v1;
    }

    private long getLogFileIndex(String p3)
    {
        String v3_1 = p3.split("_");
        if ((v3_1 != null) && (v3_1.length >= 2)) {
            try {
                return new Long(v3_1[(v3_1.length - 1)]).longValue();
            } catch (Exception) {
                return -1;
            }
        } else {
            return 10000;
        }
    }

    private long getLogFileSize(long p3)
    {
        return this.getFileSize(new StringBuilder().append(com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH).append(this.getYunkeLogPath()).append("yunke_log").append("_").append(p3).append(".log").toString());
    }

    private String getTimeString()
    {
        String v0_0 = java.util.Calendar.getInstance();
        return new StringBuilder().append("").append(v0_0.get(1)).append("-").append((v0_0.get(2) + 1)).append("-").append(v0_0.get(5)).append(" ").append(v0_0.get(11)).append(":").append(v0_0.get(12)).append(":").append(v0_0.get(13)).toString();
    }

    private boolean hasLog()
    {
        try {
            int v1_2;
            if (this.mLogStr.size() <= 0) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
        } catch (int v1_3) {
            throw v1_3;
        }
        return v1_2;
    }

    private void init()
    {
        this.createLogPath();
        this.resetCurLogFileIndex(0);
        this.createLogThread();
        return;
    }

    private boolean isFileExist(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            return new java.io.File(p2).exists();
        } else {
            return 0;
        }
    }

    private String popLog()
    {
        try {
            String v1_0 = "";
        } catch (String v1_1) {
            throw v1_1;
        }
        if (this.mLogStr.size() > 0) {
            v1_0 = ((String) this.mLogStr.remove(0));
        }
        return v1_0;
    }

    private String preprocessLog(String p3, String p4, int p5)
    {
        return new StringBuilder().append(new StringBuilder().append(this.getTimeString()).append(" ").append(com.yunke.util.YunkeLogBase.LOGCAT_LEVEL_STR[p5]).append("/").append(p4).append(": ").toString()).append(p3).toString();
    }

    private void removeEarlyLogFile()
    {
        int v1_10 = new java.io.File(new StringBuilder().append(com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH).append(this.getYunkeLogPath()).toString()).listFiles();
        if ((v1_10 != 0) && (v1_10.length != 0)) {
            if (v1_10.length >= 30) {
                long v4_1 = -1;
                long v6 = 2147483647;
                long v8_0 = v1_10.length;
                StringBuilder v9_2 = 0;
                int v10_1 = 0;
                int v11_0 = 0;
                while (v10_1 < v8_0) {
                    int v12_3 = v1_10[v10_1];
                    String v13_1 = v12_3.getName();
                    if ((v13_1 != null) && (v13_1.length() != 0)) {
                        long v14_1 = v13_1.length();
                        if (v14_1 > 4) {
                            long v14_4 = this.getLogFileIndex(v13_1.substring(v9_2, (v14_1 - 4)));
                            if (v14_4 < 0) {
                                com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("removeEarlyLogFile: found invalid file name. ").append(v13_1).toString());
                                v12_3.delete();
                            }
                            if (v14_4 > v4_1) {
                                v4_1 = v14_4;
                            }
                            if (v14_4 < v6) {
                                v6 = v14_4;
                            }
                            v11_0++;
                        }
                    }
                    v10_1++;
                    v9_2 = 0;
                }
                com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: num=").append(v11_0).append(" max_index=").append(v4_1).append(" min_index=").append(v6).append(" ").append(this.getYunkeLogPath()).toString());
                if (v11_0 > 30) {
                    int v11_1 = (v11_0 - 30);
                    long v4_4 = (v4_1 + 1);
                    int v1_1 = 0;
                    while (v6 < v4_4) {
                        if (v1_1 < v11_1) {
                            int v10_11 = new StringBuilder().append(com.yunke.util.YunkeLogBase.ENV_STORAGE_PATH).append(this.getYunkeLogPath()).append("yunke_log").append("_").append(v6).append(".log").toString();
                            if (this.isFileExist(v10_11)) {
                                com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: remove ").append(v10_11).append(" ").append(this.getYunkeLogPath()).toString());
                                int v10_0 = this.deleteFile(v10_11);
                                if ((v10_0 == 0) || (v10_0 == 2)) {
                                    v1_1++;
                                }
                            }
                            v6++;
                        } else {
                            com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: removed enought. remove=").append(v11_1).append(" ").append(this.getYunkeLogPath()).toString());
                            break;
                        }
                    }
                }
                return;
            } else {
                com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: too less log file number. ").append(v1_10.length).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.removeEarlyLogFile: no log ").append(this.getYunkeLogPath()).toString());
            return;
        }
    }

    private void resetCurLogFileIndex(boolean p10)
    {
        try {
            long v1_2 = this.getCurMaxLogFileIndex();
        } catch (long v10_2) {
            throw v10_2;
        }
        if (p10 == 0) {
            long v5 = this.getLogFileSize(v1_2);
            if (v5 >= 0) {
                if (v5 >= 314572800) {
                    this.mCurLogFileIndex = (v1_2 + 1);
                } else {
                    this.mCurLogFileIndex = v1_2;
                }
            } else {
                this.mCurLogFileIndex = v1_2;
            }
        } else {
            this.mCurLogFileIndex = (v1_2 + 1);
        }
        return;
    }

    void d(String p2, String p3)
    {
        android.util.Log.d(p2, new String(p3));
        this.addLog(p2, p3, 4);
        return;
    }

    void e(String p2, String p3)
    {
        android.util.Log.e(p2, new String(p3));
        this.addLog(p2, p3, 2);
        return;
    }

    void e(String p3, String p4, Exception p5)
    {
        android.util.Log.e(p3, new String(p4), p5);
        java.io.StringWriter v0_3 = new java.io.StringWriter();
        p5.printStackTrace(new java.io.PrintWriter(v0_3));
        this.addLog(p3, new StringBuilder().append(p4).append("\n").append(v0_3.toString()).toString(), 2);
        return;
    }

    protected String getClassName()
    {
        return "YunkeLog";
    }

    protected abstract String getYunkeLogPath();

    void i(String p2, String p3)
    {
        android.util.Log.i(p2, new String(p3));
        this.addLog(p2, p3, 6);
        return;
    }

    void v(String p3, String p4)
    {
        com.yunke.util.YunkeLogLog.v("YunkeLog", new StringBuilder().append("YunkeLogBase.v: adb enable=true ").append(this.getYunkeLogPath()).toString());
        android.util.Log.v(p3, new String(p4));
        this.addLog(p3, p4, 5);
        return;
    }

    void w(String p2, String p3)
    {
        android.util.Log.w(p2, new String(p3));
        this.addLog(p2, p3, 3);
        return;
    }

    void wtf(String p2, String p3)
    {
        android.util.Log.wtf(p2, new String(p3));
        this.addLog(p2, p3, 1);
        return;
    }
}
