package com.yunke.versioncontrol.utils;
public class AppCrashHandler implements java.lang.Thread$UncaughtExceptionHandler {
    private static final String TAG = "AppCrashHandler";
    private static com.yunke.versioncontrol.utils.AppCrashHandler mAppCrasHandler;
    private android.content.Context mContext;
    private Thread$UncaughtExceptionHandler mDefaultCrashHandler;

    private AppCrashHandler(android.content.Context p2)
    {
        this.mDefaultCrashHandler = 0;
        this.mContext = p2;
        this.mDefaultCrashHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    public static com.yunke.versioncontrol.utils.AppCrashHandler getInstance(android.content.Context p1)
    {
        if (com.yunke.versioncontrol.utils.AppCrashHandler.mAppCrasHandler == null) {
            com.yunke.versioncontrol.utils.AppCrashHandler.mAppCrasHandler = new com.yunke.versioncontrol.utils.AppCrashHandler(p1);
        }
        return com.yunke.versioncontrol.utils.AppCrashHandler.mAppCrasHandler;
    }

    private static boolean isDeadSystemException(Throwable p2)
    {
        while (p2 != null) {
            Throwable v0_3 = p2.getClass().getName();
            if ((!"android.os.DeadSystemException".equals(v0_3)) && (!"android.os.DeadSystemRuntimeException".equals(v0_3))) {
                if (p2.getCause() == p2) {
                    break;
                }
                p2 = p2.getCause();
            } else {
                return 1;
            }
        }
        return 0;
    }

    public void uncaughtException(Thread p4, Throwable p5)
    {
        if (!com.yunke.versioncontrol.utils.AppCrashHandler.isDeadSystemException(p5)) {
            com.elvishew.xlog.XLog$Log.e("AppCrashHandler", "AppCrashHandler.uncaughtException ", new Exception("app crashed.", p5));
            Thread$UncaughtExceptionHandler v0_3 = this.mDefaultCrashHandler;
            if (v0_3 == null) {
                android.os.Process.killProcess(android.os.Process.myPid());
                return;
            } else {
                v0_3.uncaughtException(p4, p5);
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.w("AppCrashHandler", "system_server died, swallow exception and exit silently.");
            com.elvishew.xlog.XLog$Log.e("AppCrashHandler", "DeadSystemException detail", p5);
            android.os.Process.killProcess(android.os.Process.myPid());
            return;
        }
    }
}
