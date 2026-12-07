package com.yunke.aiassistance;
public final class AiAssistanceApp extends android.app.Application {
    public static final int $stable = 0;
    public static final com.yunke.aiassistance.AiAssistanceApp$Companion Companion = None;
    private static final String TAG = "AiAssistanceApp";

    static AiAssistanceApp()
    {
        com.yunke.aiassistance.AiAssistanceApp.Companion = new com.yunke.aiassistance.AiAssistanceApp$Companion(0);
        return;
    }

    public AiAssistanceApp()
    {
        return;
    }

    private final String getLogPath()
    {
        return "/storage/emulated/0/.yunke_log/aiAssistance/";
    }

    private final void initXLog()
    {
        String v0_8 = new com.elvishew.xlog.LogConfiguration$Builder().logLevel(-2147483648).tag("aiAssist").build();
        new com.elvishew.xlog.printer.AndroidPrinter(1);
        String v1_1 = this.getLogPath();
        String v2_1 = new com.elvishew.xlog.printer.Printer[1];
        v2_1[0] = new com.elvishew.xlog.printer.file.FilePrinter$Builder(v1_1).fileNameGenerator(((com.elvishew.xlog.printer.file.naming.FileNameGenerator) new com.elvishew.xlog.printer.file.naming.DateFileNameGenerator())).cleanStrategy(((com.elvishew.xlog.printer.file.clean.CleanStrategy) new com.elvishew.xlog.printer.file.clean.FileLastModifiedCleanStrategy(2592000000))).backupStrategy(((com.elvishew.xlog.printer.file.backup.BackupStrategy) new com.yunke.aiassistance.AiAssistanceApp$YunkeBackupStrategy(157286400))).flattener(((com.elvishew.xlog.flattener.Flattener2) new com.elvishew.xlog.flattener.ClassicFlattener())).build();
        com.elvishew.xlog.XLog.init(v0_8, v2_1);
        com.elvishew.xlog.XLog$Log.d("AiAssistanceApp", new StringBuilder("initXLog logPath=").append(v1_1).toString());
        return;
    }

    protected void attachBaseContext(android.content.Context p1)
    {
        super.attachBaseContext(p1);
        this.initXLog();
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.auxiliary.util.YunkeUtil.INSTANCE.grantRuntimePermissionKeepAlive(((android.content.Context) this));
        com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.init(((android.content.Context) this));
        com.yunke.enterprise.service.common.AppEnv.setAppContext(((android.content.Context) this));
        com.yunke.auxiliary.AuxiliaryUtil.initAIAuxiliary(((android.content.Context) this));
        com.elvishew.xlog.XLog$Log.d("AiAssistanceApp", "AiAssistanceApp onCreate");
        return;
    }
}
