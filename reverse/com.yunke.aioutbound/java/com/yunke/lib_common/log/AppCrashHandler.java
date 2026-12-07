package com.yunke.lib_common.log;
public final class AppCrashHandler implements java.lang.Thread$UncaughtExceptionHandler {
    public static final com.yunke.lib_common.log.AppCrashHandler INSTANCE = None;
    private static final String TAG = "AppCrashHandler";
    private static android.content.Context mContext;
    private static Thread$UncaughtExceptionHandler mDefaultCrashHandler;

    static AppCrashHandler()
    {
        com.yunke.lib_common.log.AppCrashHandler.INSTANCE = new com.yunke.lib_common.log.AppCrashHandler();
        return;
    }

    private AppCrashHandler()
    {
        return;
    }

    private final void restartApp()
    {
        try {
            RuntimeException v2_0 = com.yunke.lib_common.log.AppCrashHandler.mContext;
        } catch (RuntimeException v2_4) {
            v2_4.printStackTrace();
            return;
        }
        if (v2_0 != null) {
            String v0_2 = v2_0.getPackageManager().getLaunchIntentForPackage(v2_0.getPackageName());
            if (v0_2 != null) {
                v0_2.addFlags(335577088);
                com.yunke.lib_common.log.CrashResumeFlag.INSTANCE.mark();
                v2_0.startActivity(v0_2);
                android.os.Process.killProcess(android.os.Process.myPid());
                System.exit(0);
                RuntimeException v2_3 = new RuntimeException;
                v2_3("System.exit returned normally, while it was supposed to halt JVM.");
                throw v2_3;
            }
        } else {
        }
        return;
    }

    public final void init(android.content.Context p1)
    {
        p1.getClass();
        com.yunke.lib_common.log.AppCrashHandler.mContext = p1;
        com.yunke.lib_common.log.AppCrashHandler.mDefaultCrashHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    public void uncaughtException(Thread p4, Throwable p5)
    {
        p4.getClass();
        p5.getClass();
        if ((!(p5 instanceof java.net.SocketException)) && ((!(p5 instanceof java.net.ConnectException)) && (!(p5 instanceof java.net.UnknownHostException)))) {
            String v4_1 = new StringBuffer();
            String v1_1 = new java.io.StringWriter();
            java.io.PrintWriter v2_1 = new java.io.PrintWriter(v1_1);
            p5.printStackTrace(v2_1);
            StringBuilder v5_1 = p5.getCause();
            while (v5_1 != null) {
                v5_1.printStackTrace();
                v5_1 = v5_1.getCause();
            }
            v2_1.close();
            v4_1.append(v1_1.toString());
            StringBuilder v5_4 = new StringBuilder();
            v5_4.append("应用崩溃 uncaughtException------");
            v5_4.append(v4_1);
            com.yunke.lib_common.util.LogUtil.w("AppCrashHandler", v5_4.toString());
            this.restartApp();
            return;
        } else {
            ec4.w("忽略网络异常: ", p5.getMessage(), "AppCrashHandler");
            return;
        }
    }
}
