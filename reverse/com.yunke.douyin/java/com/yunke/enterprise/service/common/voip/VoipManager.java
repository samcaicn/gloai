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

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.SerialExecutor -$$Nest$fgetexecutor(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        return p0.executor;
    }

    static bridge synthetic java.util.Map -$$Nest$fgetvoipSupportMap(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        return p0.voipSupportMap;
    }

    static bridge synthetic void -$$Nest$mtimerCheckVoip(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        p0.timerCheckVoip();
        return;
    }

    static bridge synthetic void -$$Nest$mupdateVoipSupportPackages(com.yunke.enterprise.service.common.voip.VoipManager p0)
    {
        p0.updateVoipSupportPackages();
        return;
    }

    static VoipManager()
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

    synthetic VoipManager(com.yunke.enterprise.service.common.voip.VoipManager-IA p1)
    {
        return;
    }

    public static com.yunke.enterprise.service.common.voip.VoipManager getInstance()
    {
        return ((com.yunke.enterprise.service.common.voip.VoipManager) com.yunke.enterprise.service.common.voip.VoipManager.INSTANCE.get());
    }

    static synthetic void lambda$notifyVoipSupportChange$3(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p1, java.util.List p2)
    {
        p1.onVoipSupportChange(new java.util.ArrayList(p2));
        return;
    }

    static synthetic void lambda$notifyVoipSupportChange$4(java.util.List p2, com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p3)
    {
        new com.yunke.enterprise.service.common.scheduler.SerialExecutor().execute(new com.yunke.enterprise.service.common.voip.VoipManager$$ExternalSyntheticLambda1(p3, p2));
        return;
    }

    private void notifyVoipSupportChange(java.util.List p3)
    {
        this.executor.execute(new com.yunke.enterprise.service.common.voip.VoipManager$$ExternalSyntheticLambda5(this, p3));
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
                com.elvishew.xlog.XLog$Log.e("VoipManager", new StringBuilder("installPackageInner register receiver err: ").append(v1_2).toString(), v1_2);
            }
        }
        return;
    }

    private void timerCheckVoip()
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(this.mContext, new StringBuilder("VoipManager_").append(System.currentTimeMillis()).toString(), com.yunke.enterprise.service.common.voip.VoipManager.VOIP_CHECK_INTERVAL, new com.yunke.enterprise.service.common.voip.VoipManager$2(this));
        return;
    }

    private declared_synchronized void updateVoipSupportPackages()
    {
        try {
            String v1_2 = new java.util.concurrent.atomic.AtomicBoolean(0);
            this.voipSupportMap.forEach(new com.yunke.enterprise.service.common.voip.VoipManager$$ExternalSyntheticLambda2(this, v1_2));
        } catch (java.util.ArrayList v0_5) {
            throw v0_5;
        }
        if (v1_2.get()) {
            com.elvishew.xlog.XLog$Log.i("VoipManager", new StringBuilder("updateVoipSupportPackages change: ").append(this.voipSupportPackages).toString());
            this.notifyVoipSupportChange(this.voipSupportPackages);
        }
        return;
    }

    public void addVoipSupportListener(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p3)
    {
        this.executor.execute(new com.yunke.enterprise.service.common.voip.VoipManager$$ExternalSyntheticLambda4(this, p3));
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
        com.elvishew.xlog.XLog$Log.i("VoipManager", new StringBuilder("init voipSupportMap: ").append(p4).toString());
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

    synthetic void lambda$addVoipSupportListener$1$com-yunke-enterprise-service-common-voip-VoipManager(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p2)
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

    synthetic void lambda$notifyVoipSupportChange$5$com-yunke-enterprise-service-common-voip-VoipManager(java.util.List p3)
    {
        this.voipSupportListeners.forEach(new com.yunke.enterprise.service.common.voip.VoipManager$$ExternalSyntheticLambda3(p3));
        return;
    }

    synthetic void lambda$removeVoipSupportListener$2$com-yunke-enterprise-service-common-voip-VoipManager(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p2)
    {
        if (p2 != null) {
            this.voipSupportListeners.remove(p2);
            return;
        } else {
            return;
        }
    }

    synthetic void lambda$updateVoipSupportPackages$0$com-yunke-enterprise-service-common-voip-VoipManager(java.util.concurrent.atomic.AtomicBoolean p4, String p5, String p6)
    {
        String v6_4 = com.yunke.enterprise.service.common.AppUtils.isAppInstalled(this.mContext, p6);
        if ((v6_4 == null) || (this.voipSupportPackages.contains(p5))) {
            if ((v6_4 == null) && (this.voipSupportPackages.contains(p5))) {
                p4.set(1);
                this.voipSupportPackages.remove(p5);
                com.elvishew.xlog.XLog$Log.i("VoipManager", new StringBuilder("updateVoipSupportPackages remove: ").append(p5).toString());
            }
        } else {
            p4.set(1);
            this.voipSupportPackages.add(p5);
            com.elvishew.xlog.XLog$Log.i("VoipManager", new StringBuilder("updateVoipSupportPackages add: ").append(p5).toString());
        }
        return;
    }

    public void removeVoipSupportListener(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p3)
    {
        this.executor.execute(new com.yunke.enterprise.service.common.voip.VoipManager$$ExternalSyntheticLambda0(this, p3));
        return;
    }
}
