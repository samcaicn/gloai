package com.yunke.oppo.voip;
public class CrashHandler implements java.lang.Thread$UncaughtExceptionHandler {
    private android.content.Context context;
    private Thread$UncaughtExceptionHandler defaultUncaught;

    public CrashHandler(android.content.Context p1)
    {
        this.context = p1;
        this.defaultUncaught = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    private boolean handleException(Throwable p1)
    {
        if (p1 != 0) {
            try {
                this.saveCrashInfoFile(p1);
            } catch (int v1_1) {
                v1_1.printStackTrace();
            }
            return 1;
        } else {
            return 0;
        }
    }

    private void saveCrashInfoFile(Throwable p11)
    {
        StringBuffer v2_1 = new StringBuffer("\n\n\n\n");
        try {
            java.io.PrintWriter v3_0 = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 1);
        } catch (Exception) {
            v2_1.append("an error occured while writing file...\r\n");
            com.elvishew.xlog.XLog$Log.e("CrashHandler", v2_1.toString());
            return;
        }
        if (v3_0 != null) {
            int v6_3 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
            StringBuffer v7_7 = this.context.getPackageName();
            StringBuffer v8_6 = new StringBuilder().append(v3_0.versionName).append("").toString();
            java.io.StringWriter v0_2 = new StringBuilder().append(v3_0.versionCode).append("").toString();
            v2_1.append("crash_time:").append(v6_3).append("\n");
            v2_1.append("package_name:").append(v7_7).append("\n");
            v2_1.append("version_name:").append(v8_6).append("\n");
            v2_1.append("version_code:").append(v0_2).append("\n");
        }
        java.io.StringWriter v0_5 = android.os.Build.getDeclaredFields();
        java.io.PrintWriter v3_17 = v0_5.length;
        int v6_0 = 0;
        while (v6_0 < v3_17) {
            StringBuffer v7_8 = v0_5[v6_0];
            v7_8.setAccessible(1);
            try {
                v2_1.append(v7_8.getName()).append(v7_8.get(0).toString()).append("\n");
            } catch (Exception) {
            }
            v6_0++;
        }
        java.io.StringWriter v0_7 = new java.io.StringWriter();
        java.io.PrintWriter v3_19 = new java.io.PrintWriter(v0_7);
        p11.printStackTrace(v3_19);
        String v11_1 = p11.getCause();
        while (v11_1 != null) {
            v11_1.printStackTrace(v3_19);
            v11_1 = v11_1.getCause();
        }
        v3_19.flush();
        v3_19.close();
        v2_1.append(v0_7.toString());
        com.elvishew.xlog.XLog$Log.e("CrashHandler", v2_1.toString());
        return;
    }

    public String getGlobalpath()
    {
        return new StringBuilder().append(this.context.getExternalFilesDir("log").getPath()).append(java.io.File.separator).toString();
    }

    public void uncaughtException(Thread p2, Throwable p3)
    {
        p3.printStackTrace();
        if (!this.handleException(p3)) {
            Thread$UncaughtExceptionHandler v0_1 = this.defaultUncaught;
            if (v0_1 != null) {
                v0_1.uncaughtException(p2, p3);
                return;
            }
        }
        android.os.SystemClock.sleep(1000);
        android.os.Process.killProcess(android.os.Process.myPid());
        System.exit(1);
        return;
    }
}
