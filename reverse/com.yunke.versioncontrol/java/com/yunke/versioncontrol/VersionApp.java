package com.yunke.versioncontrol;
public class VersionApp extends android.app.Application implements androidx.work.Configuration$Provider {
    private static final int CLONE_USER_ID = 999;
    private static final String TAG = "VersionApp";
    private static android.content.Context context;
    private static final android.os.Handler handler;
    public static com.yunke.versioncontrol.utils.SharedPrefUtil mSharedPrefUtil;
    private static int mainThreadId;
    private int countActivity;
    private boolean isBackground;
    private com.yunke.versioncontrol.receiver.VersionReceiver mReceiver;

    static VersionApp()
    {
        com.yunke.versioncontrol.VersionApp.handler = new android.os.Handler();
        return;
    }

    public VersionApp()
    {
        this.countActivity = 0;
        this.isBackground = 0;
        return;
    }

    public static synthetic boolean a(String p0, javax.net.ssl.SSLSession p1)
    {
        return com.yunke.versioncontrol.VersionApp.lambda$initNetworkConfig$0(p0, p1);
    }

    public static synthetic String access$000()
    {
        return com.yunke.versioncontrol.VersionApp.TAG;
    }

    public static synthetic int access$100(com.yunke.versioncontrol.VersionApp p0)
    {
        return p0.countActivity;
    }

    public static synthetic int access$108(com.yunke.versioncontrol.VersionApp p2)
    {
        int v0 = p2.countActivity;
        p2.countActivity = (v0 + 1);
        return v0;
    }

    public static synthetic int access$110(com.yunke.versioncontrol.VersionApp p2)
    {
        int v0 = p2.countActivity;
        p2.countActivity = (v0 - 1);
        return v0;
    }

    public static synthetic boolean access$200(com.yunke.versioncontrol.VersionApp p0)
    {
        return p0.isBackground;
    }

    public static synthetic boolean access$202(com.yunke.versioncontrol.VersionApp p0, boolean p1)
    {
        p0.isBackground = p1;
        return p1;
    }

    public static synthetic void b(com.yunke.versioncontrol.VersionApp p0)
    {
        p0.lambda$initOtherComponentsAsync$1();
        return;
    }

    private void checkUIHideStatus()
    {
        try {
            String v1_2 = com.yunke.versioncontrol.periodic.ConfigSettingMission.hideVersionControlUI(this.getApplicationContext());
            StringBuilder v3_1 = new StringBuilder("version app create hideVersionControlUI:");
            v3_1.append(v1_2);
            com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.VersionApp.TAG, v3_1.toString());
            return;
        } catch (Exception v0_2) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to check hideVersionControlUI", v0_2);
            return;
        }
    }

    private void createDirectories()
    {
        try {
            com.yunke.versioncontrol.utils.FileUtils.createDir("/storage/emulated/0/backup_yunke/app");
            return;
        } catch (Exception v0_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to create backup directories", v0_1);
            return;
        }
    }

    public static declared_synchronized android.content.Context getContext()
    {
        return com.yunke.versioncontrol.VersionApp.context;
    }

    public static android.os.Handler getHandler()
    {
        return com.yunke.versioncontrol.VersionApp.handler;
    }

    public static int getMainThreadId()
    {
        return com.yunke.versioncontrol.VersionApp.mainThreadId;
    }

    private void initAppCrashHandler()
    {
        try {
            com.yunke.versioncontrol.utils.AppCrashHandler.getInstance(this.getApplicationContext());
            return;
        } catch (Exception v0_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to initialize AppCrashHandler", v0_1);
            return;
        }
    }

    private void initBackgroundCallBack()
    {
        this.registerActivityLifecycleCallbacks(new com.yunke.versioncontrol.VersionApp$1(this));
        return;
    }

    private void initEssentialComponents()
    {
        try {
            this.initReceivers();
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.VersionApp.TAG, "Essential components initialized successfully");
            return;
        } catch (Exception v0_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to initialize essential components", v0_1);
            return;
        }
    }

    private void initNetworkConfig()
    {
        try {
            String v1_4 = java.util.concurrent.TimeUnit.SECONDS;
            F1.d.k(new okhttp3.OkHttpClient$Builder().protocols(java.util.Collections.singletonList(okhttp3.Protocol.HTTP_1_1)).addInterceptor(new com.yunke.versioncontrol.net.DataEncryptInterceptor()).sslSocketFactory(com.yunke.versioncontrol.utils.SSLHelper.getTrustAllSSLSocketFactory(), com.yunke.versioncontrol.utils.SSLHelper.getTrustAllManager()).hostnameVerifier(new com.yunke.versioncontrol.f()).connectTimeout(30, v1_4).readTimeout(60, v1_4).writeTimeout(60, v1_4).dns(new com.yunke.versioncontrol.net.ApiDns()).retryOnConnectionFailure(1).build());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.VersionApp.TAG, "Network config initialized successfully");
            return;
        } catch (Exception v0_12) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to create OkHttpClient", v0_12);
            return;
        }
    }

    private void initOtherComponentsAsync()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.c(this, 2));
        return;
    }

    private void initReceivers()
    {
        try {
            this.initVersionReceiver();
            return;
        } catch (Exception v0) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to initialize receivers", v0);
            return;
        }
    }

    private void initUmeng()
    {
        com.umeng.commonsdk.UMConfigure.preInit(this, "69a917556f259537c76dca72", "YYGL");
        com.umeng.commonsdk.UMConfigure.setLogEnabled(1);
        com.umeng.commonsdk.UMConfigure.init(this, "69a917556f259537c76dca72", "YYGL", 1, "");
        com.umeng.analytics.MobclickAgent.setSessionContinueMillis(30000);
        return;
    }

    private void initVersionReceiver()
    {
        this.mReceiver = new com.yunke.versioncontrol.receiver.VersionReceiver();
        android.content.IntentFilter v0_3 = new android.content.IntentFilter();
        v0_3.addAction("com.yunke.enterprisep.unBind");
        v0_3.addAction("android.intent.action.PACKAGE_ADDED");
        v0_3.addAction("android.intent.action.PACKAGE_REPLACED");
        v0_3.addAction("android.intent.action.PACKAGE_REMOVED");
        v0_3.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        v0_3.addDataScheme("package");
        v0_3.setPriority(1000);
        com.yunke.versioncontrol.VersionApp.context.registerReceiver(this.mReceiver, v0_3);
        return;
    }

    private void initWorkManager()
    {
        try {
            this.initYunkePeriodicWork();
            return;
        } catch (Exception v0) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to PeriodicWork", v0);
            return;
        }
    }

    private void initXlog()
    {
        try {
            com.yunke.versioncontrol.utils.FileUtils.createDir("/storage/emulated/0/.yunke_log/version_control/");
            com.elvishew.xlog.LogConfiguration v2_1 = new com.elvishew.xlog.LogConfiguration$Builder().logLevel(-2147483648).tag("yunkeVer").build();
            new com.elvishew.xlog.printer.AndroidPrinter(1);
            Exception v0_1 = new com.elvishew.xlog.printer.Printer[1];
            v0_1[0] = new com.elvishew.xlog.printer.file.FilePrinter$Builder("/storage/emulated/0/.yunke_log/version_control/").fileNameGenerator(new com.elvishew.xlog.printer.file.naming.DateFileNameGenerator()).backupStrategy(new com.yunke.versioncontrol.xlog.YunkeBackupStrategy(10485760)).cleanStrategy(new com.elvishew.xlog.printer.file.clean.FileLastModifiedCleanStrategy(2592000000)).logFlattener(new com.elvishew.xlog.flattener.ClassicFlattener()).flattener(new com.yunke.versioncontrol.xlog.DecrytFlatter(com.yunke.versioncontrol.VersionApp.context)).build();
            com.elvishew.xlog.XLog.init(v2_1, v0_1);
            return;
        } catch (Exception v0_2) {
            v0_2.printStackTrace();
            return;
        }
    }

    private void initYunkePeriodicWork()
    {
        com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.enqueuePeriodicWork(this);
        return;
    }

    private static synthetic boolean lambda$initNetworkConfig$0(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    private synthetic void lambda$initOtherComponentsAsync$1()
    {
        try {
            com.yunke.versioncontrol.VersionApp.mSharedPrefUtil = new com.yunke.versioncontrol.utils.SharedPrefUtil(this, "versioncontrol_pref");
            this.initNetworkConfig();
            this.requestDomain();
            this.createDirectories();
            this.initAppCrashHandler();
            this.checkUIHideStatus();
            this.initWorkManager();
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().reconcileStuckInstallStates();
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.VersionApp.TAG, "Other components initialized successfully");
            this.initUmeng();
            return;
        } catch (Exception v0_3) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to initialize other components", v0_3);
            return;
        }
    }

    private void requestDomain()
    {
        try {
            com.yunke.versioncontrol.utils.Constants.requestDomainByIMEI(0, 0);
            return;
        } catch (Exception v0_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.VersionApp.TAG, "Failed to request domain", v0_1);
            return;
        }
    }

    public void attachBaseContext(android.content.Context p1)
    {
        super.attachBaseContext(p1);
        com.yunke.versioncontrol.VersionApp.context = p1;
        return;
    }

    public androidx.work.Configuration getWorkManagerConfiguration()
    {
        return new androidx.work.Configuration$Builder().setMinimumLoggingLevel(4).build();
    }

    public void onCreate()
    {
        super.onCreate();
        int v0_0 = android.os.Process.myUid();
        String v1_2 = android.os.Process.myPid();
        String v2_2 = (v0_0 / 100000);
        if (v2_2 == 999) {
            android.widget.Toast.makeText(this, this.getString(2131755076), 1).show();
            android.os.Process.killProcess(v1_2);
        }
        this.initXlog();
        String v3_3 = com.yunke.versioncontrol.VersionApp.TAG;
        StringBuilder v5_1 = new StringBuilder("onCreate uid:");
        v5_1.append(v0_0);
        v5_1.append(" pid:");
        v5_1.append(v1_2);
        v5_1.append(" userId:");
        v5_1.append(v2_2);
        com.elvishew.xlog.XLog$Log.d(v3_3, v5_1.toString());
        com.yunke.enterprise.service.common.AppEnv.setAppContext(this);
        this.initBackgroundCallBack();
        int v0_4 = com.yunke.versioncontrol.utils.PhoneUtil.getProcessName();
        String v1_1 = new StringBuilder(" processName : ");
        v1_1.append(v0_4);
        com.elvishew.xlog.XLog$Log.d(v3_3, v1_1.toString());
        me.jessyan.autosize.AutoSizeConfig.getInstance().setBaseOnWidth(1);
        me.jessyan.autosize.AutoSizeConfig.getInstance().getUnitsManager().setSupportDP(int v4).setSupportSP(1);
        if (v0_4.equals(com.yunke.versioncontrol.VersionApp.context.getPackageName())) {
            com.yunke.versioncontrol.VersionApp.mainThreadId = android.os.Process.myTid();
            com.yunke.versioncontrol.InitService.ensureNotificationChannel(this);
            this.initEssentialComponents();
            this.initOtherComponentsAsync();
        }
        return;
    }

    public void onTerminate()
    {
        String v0_0 = this.mReceiver;
        if (v0_0 != null) {
            this.unregisterReceiver(v0_0);
            this.mReceiver = 0;
        }
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().shutdown();
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.VersionApp.TAG, "Application terminated successfully");
        super.onTerminate();
        return;
    }
}
