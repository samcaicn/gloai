package com.yunke.helper.rgx;
public class SampleApplicationLike extends com.tencent.tinker.entry.DefaultApplicationLike {
    public static boolean KEY_IS_OPEN_APP = False;
    public static final String OneKeyAPP_ID = "jIjlXiX9";
    private static final String TAG = "MemoryMonitor";
    public static boolean isPatchRestart = False;
    private android.content.ComponentCallbacks2 memoryCallback;
    private boolean privacyState;
    private com.yunke.helper.receiver.SystemKeyBroadcastReceiver systemKeyBroadcastReceiver;
    private com.yunke.helper.receiver.UnbundlingCompanyBroadcastReceiver unBindCompanyBroadcastReceiver;

    static SampleApplicationLike()
    {
        return;
    }

    public SampleApplicationLike(android.app.Application p1, int p2, boolean p3, long p4, long p6, android.content.Intent p8)
    {
        super(p1, p2, p3, p4, p6, p8).privacyState = 0;
        return;
    }

    public static synthetic void a()
    {
        System.exit(0);
        return;
    }

    public static synthetic void b(com.yunke.helper.rgx.SampleApplicationLike p0)
    {
        com.yunke.helper.utils.n.b(p0.getApplication().getApplicationContext());
        return;
    }

    public static synthetic void c()
    {
        try {
            Exception v0_0 = Runtime.getRuntime();
            v0_0.totalMemory();
            v0_0.freeMemory();
            System.gc();
            Thread.sleep(100);
            v0_0.totalMemory();
            v0_0.freeMemory();
            return;
        } catch (Exception v0_1) {
            v0_1.getMessage();
            return;
        }
    }

    private void closeAndroidPDialog()
    {
        Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(new Class[] {String})).setAccessible(1);
        try {
            reflect.Field v1_2 = Class.forName("android.app.ActivityThread");
            int v4_0 = new Class[0];
            Object v2_1 = v1_2.getDeclaredMethod("currentActivityThread", v4_0);
            v2_1.setAccessible(1);
            String v3_1 = new Object[0];
            Object v2_2 = v2_1.invoke(0, v3_1);
            reflect.Field v1_3 = v1_2.getDeclaredField("mHiddenApiWarningShown");
            v1_3.setAccessible(1);
            v1_3.setBoolean(v2_2, 1);
        } catch (Exception) {
        }
        return;
    }

    private void createNotifycationChannel()
    {
        android.app.NotificationManager v0_3 = ((android.app.NotificationManager) this.getApplication().getApplicationContext().getSystemService("notification"));
        android.app.NotificationChannel v1_0 = new android.app.NotificationChannel("notify", "通知", 1);
        android.app.NotificationChannel v2_1 = new android.app.NotificationChannel("update", "更新", 1);
        if (v0_3 != null) {
            v0_3.createNotificationChannel(v1_0);
            v0_3.createNotificationChannel(v2_1);
        }
        return;
    }

    public static synthetic void d(com.yunke.helper.rgx.SampleApplicationLike p11)
    {
        p11.getClass();
        try {
            Runtime v0 = Runtime.getRuntime();
            long v1_1 = (v0.totalMemory() - v0.freeMemory());
            int v3_0 = 0;
        } catch (boolean v11_2) {
            v11_2.getMessage();
            return;
        }
        while (v3_0 < 2) {
            System.gc();
            Thread.sleep(50);
            if ((v1_1 - (v0.totalMemory() - v0.freeMemory())) <= 10485760) {
                v3_0++;
            } else {
                break;
            }
        }
        if (p11.isMemoryCritical()) {
            System.runFinalization();
            Thread.sleep(50);
        }
        v0.totalMemory();
        v0.freeMemory();
        return;
    }

    static bridge synthetic String e(com.yunke.helper.rgx.SampleApplicationLike p0, int p1)
    {
        return p0.getMemoryLevelDescription(p1);
    }

    private float getAppMemoryUsage()
    {
        try {
            int v0_0 = Runtime.getRuntime();
            return ((((float) (v0_0.totalMemory() - v0_0.freeMemory())) * 1120403456) / ((float) v0_0.maxMemory()));
        } catch (Exception) {
            return 0;
        }
    }

    public static String getChannelName(android.content.Context p3)
    {
        String v0 = 0;
        if (p3 != null) {
            try {
                StringBuilder v1_3 = p3.getPackageManager();
            } catch (String v3_1) {
                v3_1.getMessage();
                if (android.text.TextUtils.isEmpty(v0)) {
                    v0 = "WEI_XIAO_ZHU";
                }
                return v0;
            }
            if (v1_3 == null) {
            } else {
                String v3_7 = v1_3.getApplicationInfo(p3.getPackageName(), 128);
                if ((v3_7 == null) || (v3_7.metaData == null)) {
                } else {
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append(v3_7.metaData.get("UMENG_CHANNEL"));
                    v1_2.append("");
                    v0 = v1_2.toString();
                }
            }
        } else {
            return 0;
        }
    }

    private String getCurrentProcessName(android.content.Context p5)
    {
        try {
            int v1 = android.os.Process.myPid();
            String v5_4 = ((android.app.ActivityManager) p5.getSystemService("activity"));
        } catch (Exception) {
            return "";
        }
        if (v5_4 == null) {
            return "";
        } else {
            String v5_5 = v5_4.getRunningAppProcesses();
            if (v5_5 == null) {
                return "";
            } else {
                String v5_1 = v5_5.iterator();
                while (v5_1.hasNext()) {
                    android.app.ActivityManager$RunningAppProcessInfo v2_2 = ((android.app.ActivityManager$RunningAppProcessInfo) v5_1.next());
                    if (v2_2.pid == v1) {
                        return v2_2.processName;
                    }
                }
                return "";
            }
        }
    }

    private String getMemoryLevelDescription(int p3)
    {
        if (p3 == 5) {
            return "前台运行-内存适中";
        } else {
            if (p3 == 10) {
                return "前台运行-内存不足";
            } else {
                if (p3 == 15) {
                    return "前台运行-内存极度不足";
                } else {
                    if (p3 == 20) {
                        return "UI隐藏";
                    } else {
                        if (p3 == 40) {
                            return "后台运行-内存不足";
                        } else {
                            if (p3 == 60) {
                                return "后台运行-内存严重不足";
                            } else {
                                if (p3 == 80) {
                                    return "后台运行-内存极度不足";
                                } else {
                                    StringBuilder v0_6 = new StringBuilder();
                                    v0_6.append("未知级别(");
                                    v0_6.append(p3);
                                    v0_6.append(")");
                                    return v0_6.toString();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void getStatusBarHeight()
    {
        com.yunke.common.utils.b0.q("key_notch_height", Math.max(this.getApplication().getResources().getDimensionPixelSize(this.getApplication().getResources().getIdentifier("status_bar_height", "dimen", "android")), 0));
        return;
    }

    private void initContentProvider()
    {
        try {
            Exception v0_1 = new java.util.HashMap();
            v0_1.put("packageName", com.blankj.utilcode.util.h.n());
            v0_1.put("appName", com.blankj.utilcode.util.h.l());
            v0_1.put("packageNameHistory", "com.yunke.helper,com.wxz.wzs,com.wxz.jd");
            Exception v0_2 = com.yunke.util.GsonUtils.a.d(v0_1);
            com.yunke.util.LogUtils v1_2 = com.yunke.util.LogUtils.a;
            String v2_2 = new StringBuilder();
            v2_2.append("wxz_config=");
            v2_2.append(v0_2);
            v1_2.c(v2_2.toString());
            String v2_4 = com.yunke.repository.db.AppDB.Companion;
            int v3_4 = v2_4.get(this.getApplication()).getWxzConfigDao().wxzConfigDelete();
            long v4_3 = v2_4.get(this.getApplication()).getWxzConfigDao().wxzConfigInsert(new com.yunke.repository.db.table.WxzConfigModel(v0_2));
            Exception v0_4 = new StringBuilder();
            v0_4.append("contentProvider deleteCount=");
            v0_4.append(v3_4);
            v0_4.append(" count=");
            v0_4.append(v4_3);
            v1_2.c(v0_4.toString());
            return;
        } catch (Exception v0_6) {
            v0_6.getMessage();
            return;
        }
    }

    private void initScreen()
    {
        com.yunke.util.LogUtils v0_1 = new android.content.IntentFilter();
        v0_1.addAction("android.intent.action.SCREEN_ON");
        v0_1.addAction("android.intent.action.SCREEN_OFF");
        v0_1.addAction("android.intent.action.USER_PRESENT");
        this.getApplication().registerReceiver(new com.yunke.helper.receiver.ScreenOnReceiver(), v0_1);
        com.yunke.helper.service.FloatWindowRefreshService.i(this.getApplication());
        com.yunke.util.LogUtils.a.c("-----initScreen----");
        return;
    }

    private void initSentry()
    {
        return;
    }

    private void initSpCancel()
    {
        try {
            String v3_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
        } catch (String v3_2) {
            com.yunke.util.GsonUtils v4_1 = new StringBuilder();
            v4_1.append("----error---");
            v4_1.append(v3_2.getMessage());
            com.yunke.util.j.c("initSpCancel", v4_1.toString());
            com.yunke.common.utils.b0.s("key_custody_time", "");
            return;
        }
        if ((android.text.TextUtils.isEmpty(v3_6)) || (((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v3_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity)) != null)) {
            return;
        } else {
            com.yunke.util.j.c("initSpCancel", "entity==null");
            com.yunke.common.utils.b0.s("key_custody_time", "");
            return;
        }
    }

    private boolean isAppMemoryLow()
    {
        int v0 = 0;
        try {
            boolean v1_3 = Runtime.getRuntime();
            boolean v1_2 = ((((float) (v1_3.totalMemory() - v1_3.freeMemory())) * 1120403456) / ((float) v1_3.maxMemory()));
            int v2_4 = ((android.app.ActivityManager) this.getApplication().getSystemService("activity"));
            android.app.ActivityManager$MemoryInfo v3_2 = new android.app.ActivityManager$MemoryInfo();
        } catch (Exception) {
            return v0;
        }
        if (v2_4 != 0) {
            v2_4.getMemoryInfo(v3_2);
        }
        if ((v1_2 <= 1116471296) && (!v3_2.lowMemory)) {
            return 0;
        } else {
            v0 = 1;
            return v0;
        }
    }

    private boolean isMemoryCritical()
    {
        int v0 = 0;
        try {
            float v1_4 = Runtime.getRuntime();
        } catch (Exception) {
            return v0;
        }
        if (((((float) (v1_4.totalMemory() - v1_4.freeMemory())) * 1120403456) / ((float) v1_4.maxMemory())) <= 1119092736) {
            return v0;
        } else {
            v0 = 1;
            return v0;
        }
    }

    private void logCurrentMemoryStatus()
    {
        String v1_3 = Runtime.getRuntime();
        Object[] v2_2 = v1_3.maxMemory();
        float v4_4 = (v1_3.totalMemory() - v1_3.freeMemory());
        String v1_2 = ((android.app.ActivityManager) this.getApplication().getSystemService("activity"));
        android.app.ActivityManager$MemoryInfo v6_2 = new android.app.ActivityManager$MemoryInfo();
        if (v1_2 != null) {
            v1_2.getMemoryInfo(v6_2);
        }
        String v5_2;
        long v7 = 1024;
        Long v9_2 = Long.valueOf(((v4_4 / 1024) / 1024));
        Long v10_2 = Long.valueOf(((v2_2 / v7) / v7));
        float v4_2 = ((((float) v4_4) * 1120403456) / ((float) v2_2));
        Object[] v2_1 = Float.valueOf(v4_2);
        Long vtmp10 = Long.valueOf(((v6_2.availMem / 1024) / 1024));
        if (!v6_2.lowMemory) {
            v5_2 = "否";
        } else {
            v5_2 = "是";
        }
        com.yunke.util.j.a("MemoryMonitor", String.format("Ὄa 内存状态 - 已用: %dMB/%dMB (%.1f%%), 系统可用: %dMB, 低内存: %s", new Object[] {v9_2, v10_2, v2_1, vtmp10, v5_2})));
        if (v4_2 <= 1117782016) {
            return;
        } else {
            com.yunke.util.j.a("MemoryMonitor", "内存使用率超过80%，建议进行清理！");
            return;
        }
    }

    private void performCriticalMemoryCleanup()
    {
        try {
            this.performModerateMemoryCleanup();
            this.performSmartGarbageCollection();
            return;
        } catch (Exception v0) {
            v0.getMessage();
            return;
        }
    }

    private void performDeepMemoryCleanup()
    {
        try {
            this.performCriticalMemoryCleanup();
            return;
        } catch (Exception v0) {
            v0.getMessage();
            return;
        }
    }

    private void performLightMemoryCleanup()
    {
        try {
            com.bumptech.glide.b.e(this.getApplication()).c();
            try {
                android.webkit.WebView.clearClientCertPreferences(0);
            } catch (Exception v0_5) {
                v0_5.getMessage();
            }
            System.gc();
            return;
        } catch (Exception v0_3) {
            v0_3.getMessage();
        } catch (Exception v0_1) {
            v0_1.getMessage();
            return;
        }
    }

    private void performMaximumGarbageCollection()
    {
        new Thread(new com.yunke.helper.rgx.e(this), "MaxGC-Thread").start();
        return;
    }

    private void performMaximumMemoryCleanup()
    {
        try {
            this.performDeepMemoryCleanup();
            this.performMaximumGarbageCollection();
            return;
        } catch (Exception v0) {
            v0.getMessage();
            return;
        }
    }

    private void performModerateMemoryCleanup()
    {
        try {
            this.performLightMemoryCleanup();
            return;
        } catch (Exception v0) {
            v0.getMessage();
            return;
        }
    }

    private void performSmartGarbageCollection()
    {
        new Thread(new com.yunke.helper.rgx.c(), "SmartGC-Thread").start();
        return;
    }

    private void securityCheck()
    {
        android.os.Handler v0_1 = com.yunke.helper.utils.o.c().e();
        if (com.yunke.helper.utils.o.c().a(this.getApplication())) {
            v0_1 = 2;
        }
        if (com.yunke.helper.utils.o.c().b()) {
            v0_1 = 3;
        }
        if (com.yunke.helper.utils.o.c().g()) {
            v0_1 = 4;
        }
        if (v0_1 > null) {
            com.yunke.helper.rgx.d v1_4 = this.getApplication();
            long v2_1 = new StringBuilder();
            v2_1.append("当前手机环境异常,程序退出error=");
            v2_1.append(v0_1);
            android.widget.Toast.makeText(v1_4, v2_1.toString(), 1).show();
            new android.os.Handler().postDelayed(new com.yunke.helper.rgx.d(), 1400);
        }
        return;
    }

    private void setupSystemMemoryMonitoring()
    {
        try {
            this.memoryCallback = new com.yunke.helper.rgx.SampleApplicationLike$2(this);
            this.getApplication().registerComponentCallbacks(this.memoryCallback);
            com.yunke.util.j.a("MemoryMonitor", "系统级内存监控已启动");
            return;
        } catch (String v1_1) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("设置系统内存监控失败: ");
            v2_1.append(v1_1.getMessage());
            com.yunke.util.j.c("MemoryMonitor", v2_1.toString());
            return;
        }
    }

    private void stopSystemMemoryMonitoring()
    {
        try {
            if (this.memoryCallback != null) {
                this.getApplication().unregisterComponentCallbacks(this.memoryCallback);
                this.memoryCallback = 0;
                com.yunke.util.j.a("MemoryMonitor", "系统级内存监控已停止");
                return;
            }
        } catch (String v1_5) {
            android.content.ComponentCallbacks2 v2_2 = new StringBuilder();
            v2_2.append("停止系统内存监控失败: ");
            v2_2.append(v1_5.getMessage());
            com.yunke.util.j.c("MemoryMonitor", v2_2.toString());
        }
        return;
    }

    private void umengInit()
    {
        com.umeng.commonsdk.UMConfigure.setLogEnabled(0);
        com.yunke.helper.rgx.b v1_3 = com.yunke.helper.UiApp.mContext;
        com.umeng.commonsdk.UMConfigure.preInit(v1_3, "5ccfa63f3fc195f120000ceb", com.yunke.helper.rgx.SampleApplicationLike.getChannelName(v1_3));
        com.yunke.helper.utils.n.d(this.getApplication());
        this.privacyState = com.yunke.common.utils.b0.b("key_privacy_agreement", 0);
        com.yunke.helper.rgx.b v1_2 = new StringBuilder();
        v1_2.append("privacyState: ");
        v1_2.append(this.privacyState);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if (this.privacyState) {
            com.umeng.commonsdk.UMConfigure.init(this.getApplication().getApplicationContext(), "5ccfa63f3fc195f120000ceb", com.yunke.helper.rgx.SampleApplicationLike.getChannelName(this.getApplication()), 1, "d62bc26d355c72b696c69d9be558cc0b");
            new Thread(new com.yunke.helper.rgx.b(this)).start();
        }
        return;
    }

    private void yunkeActivityLifeStyle()
    {
        com.yunke.view.n.c().a(new com.yunke.helper.rgx.SampleApplicationLike$1(this));
        return;
    }

    public void onBaseContextAttached(android.content.Context p2)
    {
        super.onBaseContextAttached(p2);
        com.yunke.helper.UiApp.mContext = this.getApplication();
        androidx.multidex.MultiDex.install(p2);
        try {
            com.yunke.helper.rgx.TinkerManager.getInstance().installTinker(this);
        } catch (Exception) {
        }
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.helper.rgx.SampleApplicationLike.KEY_IS_OPEN_APP = 1;
        new com.yunke.helper.utils.CrashHandler(this.getApplication());
        this.getCurrentProcessName(this.getApplication());
        com.tencent.mmkv.MMKV.initialize(this.getApplication());
        com.yunke.common.utils.d0.b(this.getApplication());
        this.umengInit();
        com.yunke.common.utils.d0.c(0);
        StringBuilder v2_6 = com.yunke.util.WorkPhonePermissionsUtil.a;
        v2_6.d(this.getApplication());
        v2_6.b(this.getApplication());
        v2_6.c(this.getApplication());
        v2_6.e(this.getApplication());
        if (this.getApplication().getPackageName().equals(this.getCurrentProcessName(this.getApplication()))) {
            com.yunke.rpa.b.f(this.getApplication());
            com.yunke.util.InjectSdkHelper.h(new com.yunke.helper.rgx.PhoneBridgeHostBridge(), this.getApplication());
            this.closeAndroidPDialog();
            this.yunkeActivityLifeStyle();
            StringBuilder v2_26 = this.getApplication().getApplicationContext().getPackageManager().getLaunchIntentForPackage(this.getApplication().getPackageName());
            com.yunke.helper.rgx.SampleApplicationLike.isPatchRestart = 0;
            if ((v2_26 != null) && (v2_26.getExtras() != null)) {
                com.yunke.helper.rgx.SampleApplicationLike.isPatchRestart = v2_26.getExtras().getBoolean("tinker_patch_restart", 0);
            }
            com.yunke.login.l0.A().H(this.getApplication(), new com.yunke.helper.rgx.SampleApplicationLike$LoginModuleInterfaceImpl());
            this.getStatusBarHeight();
            StringBuilder v2_31 = new android.os.StrictMode$VmPolicy$Builder();
            android.os.StrictMode.setVmPolicy(v2_31.build());
            v2_31.detectFileUriExposure();
            com.jeremyliao.liveeventbus.LiveEventBus.config().lifecycleObserverAlwaysActive(0).autoClear(1);
            com.demon.core.DeMonAraHelper.c(this.getApplication());
            com.yunke.helper.ui.FloatWindowUtil.Q().a0(this.getApplication());
            if (this.unBindCompanyBroadcastReceiver == null) {
                this.unBindCompanyBroadcastReceiver = new com.yunke.helper.receiver.UnbundlingCompanyBroadcastReceiver();
            }
            if (this.systemKeyBroadcastReceiver == null) {
                this.systemKeyBroadcastReceiver = new com.yunke.helper.receiver.SystemKeyBroadcastReceiver();
            }
            this.getApplication().registerReceiver(new com.yunke.helper.receiver.PingIntervalReceiver(), new android.content.IntentFilter("com.yunke.helper.awake"));
            this.getApplication().registerReceiver(this.unBindCompanyBroadcastReceiver, new android.content.IntentFilter("com.yunke.enterprisep.unBind"));
            this.getApplication().registerReceiver(this.systemKeyBroadcastReceiver, new android.content.IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            this.initScreen();
            if ((this.privacyState) && (com.yunke.helper.utils.k.f())) {
                com.yunke.helper.account.AccountControl.a.a().d();
            }
            this.initContentProvider();
            com.dianming.phoneapp.MyAccessibilityService.addDelegate(100, new com.yunke.helper.accessibility.WxzAccessibilityService(this.getApplication()));
            com.dianming.phoneapp.MyAccessibilityService.addDelegate(200, new com.yunke.helper.accessibility.WechatMaterialMsgControl(this.getApplication()));
            com.dianming.phoneapp.MyAccessibilityService.addDelegate(204, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate(this.getApplication()));
            com.dianming.phoneapp.MyAccessibilityService.addDelegate(205, new com.yunke.helper.accessibility.screenstate.ScreenStateDelegate());
            com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.d.b(this.getApplication());
            com.yunke.helper.floating.FloatingPanelManager.f(this.getApplication());
            com.yunke.helper.assistreply.AssistReplyManager.a.L(this.getApplication());
            com.dianming.phoneapp.MyAccessibilityService.addDelegate(300, new com.yunke.helper.accessibility.WhatsAppAccessibilityService());
            new com.yunke.helper.utils.CrashHandler(this.getApplication());
            com.yunke.helper.script.util.AjkScriptUtil.a.f(this.getApplication());
            this.setupSystemMemoryMonitoring();
        }
        this.initSentry();
        if (!this.getApplication().getPackageName().equals(this.getCurrentProcessName(this.getApplication()))) {
            com.yunke.util.j.a(this.getClass().getSimpleName(), "非主进程，跳过 WorkManager 初始化");
        } else {
            try {
                androidx.work.WorkManager.getInstance(this.getApplication());
                com.yunke.util.j.a(this.getClass().getSimpleName(), "WorkManager 已初始化成功");
            } catch (String v0_40) {
                String v1_27 = this.getClass().getSimpleName();
                StringBuilder v2_10 = new StringBuilder();
                v2_10.append("WorkManager 自动初始化失败，尝试手动初始化: ");
                v2_10.append(v0_40.getMessage());
                com.yunke.util.j.c(v1_27, v2_10.toString());
                try {
                    androidx.work.WorkManager.initialize(this.getApplication(), new androidx.work.Configuration$Builder().setMinimumLoggingLevel(4).build());
                    com.yunke.util.j.a(this.getClass().getSimpleName(), "WorkManager 手动初始化成功");
                } catch (String v0_46) {
                    String v1_34 = this.getClass().getSimpleName();
                    StringBuilder v2_13 = new StringBuilder();
                    v2_13.append("WorkManager 手动初始化也失败: ");
                    v2_13.append(v0_46.getMessage());
                    com.yunke.util.j.c(v1_34, v2_13.toString());
                }
            } catch (String v0_37) {
                String v1_25 = this.getClass().getSimpleName();
                StringBuilder v2_8 = new StringBuilder();
                v2_8.append("WorkManager 失败: ");
                v2_8.append(v0_37.getMessage());
                com.yunke.util.j.c(v1_25, v2_8.toString());
            }
            com.yunke.helper.ui.workmanager.MqttScheduler.a.c(this.getApplication());
            com.yunke.helper.ui.workmanager.FailedTaskScheduler.c(this.getApplication(), 30);
            com.yunke.helper.ui.workmanager.FunctionClickStatisticsScheduler.d(this.getApplication(), 15);
            com.yunke.util.j.a(this.getClass().getSimpleName(), "所有定时任务启动成功");
        }
        com.blankj.utilcode.util.h1.h(com.yunke.helper.appwidget.service.WidgetUpdateService);
        this.initSpCancel();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.k();
        return;
    }

    public void onTerminate()
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().L0();
        this.getApplication().unregisterReceiver(this.unBindCompanyBroadcastReceiver);
        this.getApplication().unregisterReceiver(this.systemKeyBroadcastReceiver);
        try {
            com.yunke.helper.autoTask.FailedTaskCacheManager.h();
            com.yunke.util.j.a(this.getClass().getSimpleName(), "失败任务缓存资源已清理");
        } catch (String v0_3) {
            String v1_2 = this.getClass().getSimpleName();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("清理失败任务缓存资源失败: ");
            v2_1.append(v0_3.getMessage());
            com.yunke.util.j.c(v1_2, v2_1.toString());
        }
        this.stopSystemMemoryMonitoring();
        super.onTerminate();
        return;
    }
}
