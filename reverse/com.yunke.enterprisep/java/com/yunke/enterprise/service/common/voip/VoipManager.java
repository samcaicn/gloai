package com.yunke.enterprise.service.common.voip;
public class VoipManager {
    private static final com.yunke.enterprise.service.common.Singleton INSTANCE = None;
    private static final String TAG = "VoipManager";
    private static final long VOIP_CHECK_INTERVAL;
    private final com.yunke.enterprise.service.common.scheduler.SerialExecutor executor;
    private android.content.Context mContext;
    private android.content.BroadcastReceiver mInstallReceiver;
    private final java.util.ArrayList voipSupportListeners;
    private java.util.Map voipSupportMap;
    private final java.util.ArrayList voipSupportPackages;

    public static VoipManager()
    {
        com.yunke.enterprise.service.common.voip.VoipManager.VOIP_CHECK_INTERVAL = java.util.concurrent.TimeUnit.MINUTES.toMillis(5);
        com.yunke.enterprise.service.common.voip.VoipManager.INSTANCE = new com.yunke.enterprise.service.common.voip.VoipManager$1();
        return;
    }

    private VoipManager()
    {
        this.executor = new com.yunke.enterprise.service.common.scheduler.SerialExecutor();
        this.voipSupportMap = new java.util.HashMap();
        this.voipSupportPackages = new java.util.ArrayList();
        this.voipSupportListeners = new java.util.ArrayList();
        this.voipSupportMap.put("com.tencent.mm", "com.android.mydb");
        this.voipSupportMap.put("com.tencent.wework", "com.android.wework");
        if (com.yunke.enterprise.service.common.RomUtils.isOppo()) {
            this.voipSupportMap.put("com.whatsapp", "com.yunke.whats.app");
            this.voipSupportMap.put("com.whatsapp.business", "com.yunke.whats4b");
        }
        if (com.yunke.enterprise.service.common.RomUtils.isVivo()) {
            this.voipSupportMap.put("com.ss.android.lark", "com.android.feishu");
        }
        return;
    }

    public synthetic VoipManager(int p1)
    {
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p0, java.util.List p1)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.lambda$notifyVoipSupportChange$4(p1, p0);
        return;
    }

    public static synthetic void b(com.yunke.enterprise.service.common.voip.VoipManager p0, java.util.List p1)
    {
        p0.lambda$notifyVoipSupportChange$5(p1);
        return;
    }

    public static synthetic void c(com.yunke.enterprise.service.common.voip.VoipManager p0, com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p1)
    {
        p0.lambda$addVoipSupportListener$1(p1);
        return;
    }

    public static synthetic void d(com.yunke.enterprise.service.common.voip.VoipManager p0, java.util.concurrent.atomic.AtomicBoolean p1, String p2, String p3)
    {
        p0.lambda$updateVoipSupportPackages$0(p1, p2, p3);
        return;
    }

    public static synthetic void e(com.yunke.enterprise.service.common.voip.VoipManager p0, com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p1)
    {
        p0.lambda$removeVoipSupportListener$2(p1);
        return;
    }

    public static synthetic void f(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p0, java.util.List p1)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.lambda$notifyVoipSupportChange$3(p0, p1);
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.SerialExecutor g(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        return p0.executor;
    }

    public static com.yunke.enterprise.service.common.voip.VoipManager getInstance()
    {
        return ((com.yunke.enterprise.service.common.voip.VoipManager) com.yunke.enterprise.service.common.voip.VoipManager.INSTANCE.get());
    }

    public static bridge synthetic java.util.Map h(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        return p0.voipSupportMap;
    }

    public static bridge synthetic void i(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        p0.timerCheckVoip();
        return;
    }

    public static bridge synthetic void j(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        p0.updateVoipSupportPackages();
        return;
    }

    private synthetic void lambda$addVoipSupportListener$1(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p2)
    {
        if (p2 != null) {
            if (!this.voipSupportListeners.contains(p2)) {
                this.voipSupportListeners.add(p2);
            }
            return;
        } else {
            return;
        }
    }

    private static synthetic void lambda$notifyVoipSupportChange$3(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p1, java.util.List p2)
    {
        p1.onVoipSupportChange(new java.util.ArrayList(p2));
        return;
    }

    private static synthetic void lambda$notifyVoipSupportChange$4(java.util.List p3, com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p4)
    {
        new com.yunke.enterprise.service.common.scheduler.SerialExecutor().execute(new com.yunke.enterprise.service.common.voip.e(p4, p3, 1));
        return;
    }

    private synthetic void lambda$notifyVoipSupportChange$5(java.util.List p3)
    {
        this.voipSupportListeners.forEach(new com.yunke.enterprise.service.common.voip.c(p3));
        return;
    }

    private synthetic void lambda$removeVoipSupportListener$2(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p2)
    {
        if (p2 != null) {
            this.voipSupportListeners.remove(p2);
            return;
        } else {
            return;
        }
    }

    private synthetic void lambda$updateVoipSupportPackages$0(java.util.concurrent.atomic.AtomicBoolean p4, String p5, String p6)
    {
        String v6_4 = com.yunke.enterprise.service.common.AppUtils.isAppInstalled(this.mContext, p6);
        if ((v6_4 == null) || (this.voipSupportPackages.contains(p5))) {
            if ((v6_4 == null) && (this.voipSupportPackages.contains(p5))) {
                p4.set(1);
                this.voipSupportPackages.remove(p5);
                String v4_3 = new StringBuilder("updateVoipSupportPackages remove: ");
                v4_3.append(p5);
                com.elvishew.xlog.XLog$Log.i("VoipManager", v4_3.toString());
            }
        } else {
            p4.set(1);
            this.voipSupportPackages.add(p5);
            String v4_7 = new StringBuilder("updateVoipSupportPackages add: ");
            v4_7.append(p5);
            com.elvishew.xlog.XLog$Log.i("VoipManager", v4_7.toString());
        }
        return;
    }

    private void notifyVoipSupportChange(java.util.List p4)
    {
        this.executor.execute(new com.yunke.enterprise.service.common.voip.e(this, p4, 2));
        return;
    }

    private void packageStateObserve()
    {
        if (this.mInstallReceiver == null) {
            this.mInstallReceiver = new com.yunke.enterprise.service.common.voip.VoipManager$3(this);
            try {
                Exception v1_6 = new android.content.IntentFilter();
                v1_6.addAction("android.intent.action.PACKAGE_ADDED");
                v1_6.addAction("android.intent.action.PACKAGE_REMOVED");
                v1_6.addDataScheme("package");
                this.mContext.registerReceiver(this.mInstallReceiver, v1_6);
                com.elvishew.xlog.XLog$Log.i("VoipManager", "installPackageInner register receiver success");
            } catch (Exception v1_2) {
                String v2_4 = new StringBuilder("installPackageInner register receiver err: ");
                v2_4.append(v1_2);
                com.elvishew.xlog.XLog$Log.e("VoipManager", v2_4.toString(), v1_2);
            }
        }
        return;
    }

    private void timerCheckVoip()
    {
        android.content.Context v0 = this.mContext;
        String v1_1 = new StringBuilder("VoipManager_");
        v1_1.append(System.currentTimeMillis());
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(v0, v1_1.toString(), com.yunke.enterprise.service.common.voip.VoipManager.VOIP_CHECK_INTERVAL, new com.yunke.enterprise.service.common.voip.VoipManager$2(this));
        return;
    }

    private declared_synchronized void updateVoipSupportPackages()
    {
        try {
            String v1_2 = new java.util.concurrent.atomic.AtomicBoolean(0);
            this.voipSupportMap.forEach(new com.yunke.enterprise.service.common.voip.b(this, v1_2));
        } catch (java.util.ArrayList v0_4) {
            throw v0_4;
        }
        if (v1_2.get()) {
            StringBuilder v2_1 = new StringBuilder("updateVoipSupportPackages change: ");
            v2_1.append(this.voipSupportPackages);
            com.elvishew.xlog.XLog$Log.i("VoipManager", v2_1.toString());
            this.notifyVoipSupportChange(this.voipSupportPackages);
        }
        return;
    }

    public void addVoipSupportListener(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p4)
    {
        this.executor.execute(new com.yunke.enterprise.service.common.voip.a(this, p4, 1));
        return;
    }

    public java.util.ArrayList getVoipSupportPackages()
    {
        if (this.mContext != null) {
            this.updateVoipSupportPackages();
            return this.voipSupportPackages;
        } else {
            return new java.util.ArrayList(this.voipSupportMap.values());
        }
    }

    public void init(android.app.Application p2)
    {
        this.init(p2, 0);
        return;
    }

    public void init(android.app.Application p3, java.util.Map p4)
    {
        String v0_1 = new StringBuilder("init voipSupportMap: ");
        v0_1.append(p4);
        com.elvishew.xlog.XLog$Log.i("VoipManager", v0_1.toString());
        if (p4 != null) {
            this.voipSupportMap = p4;
        }
        this.mContext = p3;
        this.timerCheckVoip();
        this.packageStateObserve();
        com.elvishew.xlog.XLog$Log.i("VoipManager", "init finish");
        return;
    }

    public boolean isSupportVoip(String p2)
    {
        return this.getVoipSupportPackages().contains(p2);
    }

    public void removeVoipSupportListener(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p4)
    {
        this.executor.execute(new com.yunke.enterprise.service.common.voip.a(this, p4, 0));
        return;
    }
}
