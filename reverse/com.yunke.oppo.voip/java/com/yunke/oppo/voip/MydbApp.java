package com.yunke.oppo.voip;
public class MydbApp extends android.app.Application {
    private static final String TAG = "MydbApp";
    public static int VOIP_COUNT;
    public static android.content.Context context;
    public static com.yunke.oppo.voip.MydbApp mApp;
    private com.yunke.oppo.voip.VoipReceiver mReceiver;

    static MydbApp()
    {
        return;
    }

    public MydbApp()
    {
        this.mReceiver = 0;
        return;
    }

    public static android.content.Context getContext()
    {
        return com.yunke.oppo.voip.MydbApp.context;
    }

    public static com.yunke.oppo.voip.MydbApp getInstance()
    {
        return com.yunke.oppo.voip.MydbApp.mApp;
    }

    private void initXlog()
    {
        try {
            com.elvishew.xlog.LogConfiguration v1_4 = new java.io.File("/storage/emulated/0/.yunke_log/voip/");
        } catch (Exception) {
            com.elvishew.xlog.LogConfiguration v1_3 = new com.elvishew.xlog.LogConfiguration$Builder().logLevel(-2147483648).tag("yunkeVoip").build();
            int v2_2 = new com.elvishew.xlog.printer.AndroidPrinter(1);
            com.elvishew.xlog.printer.ConsolePrinter v4_1 = new com.elvishew.xlog.printer.ConsolePrinter();
            com.elvishew.xlog.printer.file.FilePrinter v0_7 = new com.elvishew.xlog.printer.file.FilePrinter$Builder("/storage/emulated/0/.yunke_log/voip/").fileNameGenerator(new com.elvishew.xlog.printer.file.naming.DateFileNameGenerator()).backupStrategy(new com.yunke.oppo.voip.YunkeBackupStrategy(10485760)).flattener(new com.elvishew.xlog.printer.flattener.DefaultLogFlattener()).flattener(new com.yunke.oppo.voip.DecrytFlatter(com.yunke.oppo.voip.MydbApp.context)).build();
            com.elvishew.xlog.printer.Printer[] v5_9 = new com.elvishew.xlog.printer.Printer[3];
            v5_9[0] = v2_2;
            v5_9[1] = v4_1;
            v5_9[2] = v0_7;
            com.elvishew.xlog.XLog.init(v1_3, v5_9);
            return;
        }
        if (v1_4.exists()) {
            v1_3 = new com.elvishew.xlog.LogConfiguration$Builder().logLevel(-2147483648).tag("yunkeVoip").build();
            v2_2 = new com.elvishew.xlog.printer.AndroidPrinter(1);
            v4_1 = new com.elvishew.xlog.printer.ConsolePrinter();
            v0_7 = new com.elvishew.xlog.printer.file.FilePrinter$Builder("/storage/emulated/0/.yunke_log/voip/").fileNameGenerator(new com.elvishew.xlog.printer.file.naming.DateFileNameGenerator()).backupStrategy(new com.yunke.oppo.voip.YunkeBackupStrategy(10485760)).flattener(new com.elvishew.xlog.printer.flattener.DefaultLogFlattener()).flattener(new com.yunke.oppo.voip.DecrytFlatter(com.yunke.oppo.voip.MydbApp.context)).build();
            v5_9 = new com.elvishew.xlog.printer.Printer[3];
            v5_9[0] = v2_2;
            v5_9[1] = v4_1;
            v5_9[2] = v0_7;
            com.elvishew.xlog.XLog.init(v1_3, v5_9);
            return;
        } else {
            v1_4.mkdirs();
            v1_3 = new com.elvishew.xlog.LogConfiguration$Builder().logLevel(-2147483648).tag("yunkeVoip").build();
            v2_2 = new com.elvishew.xlog.printer.AndroidPrinter(1);
            v4_1 = new com.elvishew.xlog.printer.ConsolePrinter();
            v0_7 = new com.elvishew.xlog.printer.file.FilePrinter$Builder("/storage/emulated/0/.yunke_log/voip/").fileNameGenerator(new com.elvishew.xlog.printer.file.naming.DateFileNameGenerator()).backupStrategy(new com.yunke.oppo.voip.YunkeBackupStrategy(10485760)).flattener(new com.elvishew.xlog.printer.flattener.DefaultLogFlattener()).flattener(new com.yunke.oppo.voip.DecrytFlatter(com.yunke.oppo.voip.MydbApp.context)).build();
            v5_9 = new com.elvishew.xlog.printer.Printer[3];
            v5_9[0] = v2_2;
            v5_9[1] = v4_1;
            v5_9[2] = v0_7;
            com.elvishew.xlog.XLog.init(v1_3, v5_9);
            return;
        }
    }

    protected void attachBaseContext(android.content.Context p1)
    {
        super.attachBaseContext(p1);
        com.yunke.oppo.voip.MydbApp.context = p1;
        this.initXlog();
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        new com.yunke.oppo.voip.CrashHandler(this);
        com.yunke.oppo.voip.MydbApp.context = this.getApplicationContext();
        com.elvishew.xlog.XLog$Log.d(com.yunke.oppo.voip.MydbApp.TAG, "start oppo voip");
        com.yunke.oppo.voip.Utils.creatNoMediaFile();
        java.io.File v0_2 = new java.io.File("/storage/emulated/0/backup_voip/");
        if (!v0_2.exists()) {
            v0_2.mkdirs();
        }
        java.io.File v0_4 = new java.io.File("/storage/emulated/0/backup_wechat/wechatFile/");
        if (!v0_4.exists()) {
            v0_4.mkdirs();
        }
        java.io.File v0_6 = new java.io.File("/storage/emulated/0/backup_wechat/recordTemp/");
        if (!v0_6.exists()) {
            v0_6.mkdirs();
        }
        com.yunke.oppo.voip.ScheduleAlarm.setAlarm(this);
        return;
    }

    public void onTerminate()
    {
        super.onTerminate();
        return;
    }
}
