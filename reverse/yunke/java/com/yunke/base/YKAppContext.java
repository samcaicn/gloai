package com.yunke.base;
public class YKAppContext extends o.a implements androidx.work.Configuration$Provider {
    public static final com.yunke.base.YKAppContext$Companion Companion;
    private static com.yunke.base.YKAppContext instance;
    private final kotlin.c downloadClient$delegate;
    public com.yunke.base.network.environment.a environmentProvider;
    public com.yunke.api.home.b homeUIService;
    private boolean isMainProcess;
    public com.yunke.api.live.LiveService liveService;
    private final kotlin.c oSSClient$delegate;
    private String processName;
    public com.yunke.base.data.storage.StorageManager storageManager;

    static YKAppContext()
    {
        com.yunke.base.YKAppContext.Companion = new com.yunke.base.YKAppContext$Companion(0);
        return;
    }

    public YKAppContext()
    {
        this.isMainProcess = 1;
        this.downloadClient$delegate = kotlin.d.a(com.yunke.base.YKAppContext$downloadClient$2.INSTANCE);
        this.oSSClient$delegate = kotlin.d.a(com.yunke.base.YKAppContext$oSSClient$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.base.YKAppContext access$getInstance$cp()
    {
        return com.yunke.base.YKAppContext.instance;
    }

    private final void exitApp(String p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.base.YKAppContext$exitApp$1(p7, 0), 3, 0);
        return;
    }

    public static final com.yunke.base.YKAppContext getContext()
    {
        return com.yunke.base.YKAppContext.Companion.getContext();
    }

    private final void init()
    {
        if (!this.isAppClone()) {
            com.yunke.api.live.YKLiveAppContext v0_8 = com.android.lib.base.utils.h.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "getCurrentProcessName(...)");
            this.processName = v0_8;
            com.yunke.api.live.YKLiveAppContext v0_11 = this.getPackageName();
            String v1_0 = this.processName;
            Object[] v2_0 = 0;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("processName");
                v1_0 = 0;
            }
            this.isMainProcess = kotlin.jvm.internal.Intrinsics.areEqual(v0_11, v1_0);
            com.yunke.api.live.YKLiveAppContext v0_7 = timber.log.Timber.a;
            v0_7.u(new com.yunke.base.utils.XLogTree(this, this.isMainProcess));
            String v1_4 = this.processName;
            if (v1_4 != null) {
                v2_0 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("processName");
            }
            String v1_6 = new StringBuilder();
            v1_6.append("onCreate:");
            v1_6.append(v2_0);
            StringBuilder v3_2 = new Object[0];
            v0_7.k(v1_6.toString(), v3_2);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("device:");
            v5_1.append(android.os.Build.BRAND);
            v5_1.append("/");
            v5_1.append(android.os.Build.MANUFACTURER);
            v5_1.append("/");
            v5_1.append(android.os.Build.MODEL);
            StringBuilder v3_4 = new Object[0];
            v0_7.k(v5_1.toString(), v3_4);
            com.yunke.base.app.a.a.a(this, com.yunke.base.YKAppContext$init$1.INSTANCE);
            String v1_13 = com.android.lib.base.utils.a.d();
            StringBuilder v3_7 = new StringBuilder();
            v3_7.append("appVersion:");
            v3_7.append(v1_13);
            StringBuilder v3_8 = new Object[0];
            v0_7.k(v3_7.toString(), v3_8);
            String v1_17 = this.getEnvironmentProvider().a().getName();
            StringBuilder v3_10 = new StringBuilder();
            v3_10.append("env:");
            v3_10.append(v1_17);
            Object[] v2_2 = new Object[0];
            v0_7.k(v3_10.toString(), v2_2);
            this.getStorageManager().g();
            this.getStorageManager().h();
            if (!this.isMainProcess) {
                com.yunke.api.live.YKLiveAppContext.Companion.getInstance().c(this);
                return;
            } else {
                com.yunke.base.data.d.a.p();
                com.yunke.base.app.b.a.a();
                com.yunke.base.utils.WorkPhonePermissionsUtil.a.c(this, "com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService");
                this.getHomeUIService().a(this);
                this.getLiveService().init(this);
                this.getHomeUIService().b(this);
                return;
            }
        } else {
            this.exitApp("不支持在分身中运行");
            return;
        }
    }

    private final boolean isAppClone()
    {
        if ((android.os.Process.myUid() / 100000) == 0) {
            boolean v5_1 = this.getApplicationInfo().dataDir;
            if (!v5_1) {
                v5_1 = "";
            }
            if ((!kotlin.text.StringsKt__StringsKt.K(v5_1, "/999/", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v5_1, "/user/999", 0, 2, 0))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final com.sdk.android.download.DownloadClient getDownloadClient()
    {
        return ((com.sdk.android.download.DownloadClient) this.downloadClient$delegate.getValue());
    }

    public final com.yunke.base.network.environment.a getEnvironmentProvider()
    {
        int v0_1 = this.environmentProvider;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("environmentProvider");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final com.yunke.api.home.b getHomeUIService()
    {
        int v0_1 = this.homeUIService;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("homeUIService");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final com.yunke.api.live.LiveService getLiveService()
    {
        int v0_1 = this.liveService;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveService");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final com.alibaba.sdk.android.oss.OSSClient getOSSClient()
    {
        return ((com.alibaba.sdk.android.oss.OSSClient) this.oSSClient$delegate.getValue());
    }

    public final com.yunke.base.data.storage.StorageManager getStorageManager()
    {
        int v0_1 = this.storageManager;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("storageManager");
            return 0;
        } else {
            return v0_1;
        }
    }

    public androidx.work.Configuration getWorkManagerConfiguration()
    {
        String v0_1 = new androidx.work.Configuration$Builder();
        androidx.work.Configuration v2_4 = this.getPackageName();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v2_4);
        v1_1.append(":live");
        androidx.work.Configuration v2_3 = v0_1.setDefaultProcessName(v1_1.toString()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "build(...)");
        return v2_3;
    }

    public final boolean isMainProcess()
    {
        return this.isMainProcess;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.base.YKAppContext.instance = this;
        this.init();
        return;
    }

    public final void setEnvironmentProvider(com.yunke.base.network.environment.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.environmentProvider = p2;
        return;
    }

    public final void setHomeUIService(com.yunke.api.home.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.homeUIService = p2;
        return;
    }

    public final void setLiveService(com.yunke.api.live.LiveService p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.liveService = p2;
        return;
    }

    public final void setMainProcess(boolean p1)
    {
        this.isMainProcess = p1;
        return;
    }

    public final void setStorageManager(com.yunke.base.data.storage.StorageManager p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.storageManager = p2;
        return;
    }

    public final void startMainProcess()
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.startMainProcess");
        v0_1.setPackage(this.getPackageName());
        com.yunke.base.YKAppContext.Companion.getContext().sendBroadcast(v0_1);
        return;
    }
}
