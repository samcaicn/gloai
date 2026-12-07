package com.yunke.whats4b;
public class AppCrashHandler implements java.lang.Thread$UncaughtExceptionHandler {
    private static final String TAG = "MyDBCrash";
    private static com.yunke.whats4b.AppCrashHandler mAppCrasHandler;
    private android.content.Context mContext;
    private Thread$UncaughtExceptionHandler mDefaultCrashHandler;

    static AppCrashHandler()
    {
        return;
    }

    private AppCrashHandler(android.content.Context p2)
    {
        this.mContext = 0;
        this.mDefaultCrashHandler = 0;
        this.mContext = p2;
        this.mDefaultCrashHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    public static com.yunke.whats4b.AppCrashHandler getInstance(android.content.Context p1)
    {
        if (com.yunke.whats4b.AppCrashHandler.mAppCrasHandler == null) {
            com.yunke.whats4b.AppCrashHandler.mAppCrasHandler = new com.yunke.whats4b.AppCrashHandler(p1);
        }
        return com.yunke.whats4b.AppCrashHandler.mAppCrasHandler;
    }

    public void uncaughtException(Thread p4, Throwable p5)
    {
        com.yunke.util.YunkeLog.e("MyDBCrash", "MyDBAPP.uncaughtException: com.android.mydb crashed. ", new Exception("com.android.mydb crashed.", p5));
        Thread$UncaughtExceptionHandler v0_2 = this.mDefaultCrashHandler;
        if (v0_2 == null) {
            android.os.Process.killProcess(android.os.Process.myPid());
        } else {
            v0_2.uncaughtException(p4, p5);
        }
        return;
    }
}
