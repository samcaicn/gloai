package com.yunke.enterprise.service.common.usage;
public class YkUsageObservable {
    private static final String TAG = "YkUsageObservable";
    private static volatile com.yunke.enterprise.service.common.usage.YkUsageObservable instance;
    private final com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask checkTask;
    private android.content.ComponentName lastComp;
    private String lastPkg;
    private final java.util.List mCompItems;
    private final android.content.Context mContext;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread mHandler;
    private final java.util.List mPkgItems;
    private boolean mRunning;
    private android.content.BroadcastReceiver receiver;

    public YkUsageObservable(android.content.Context p4)
    {
        this.mHandler = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread(0, "YkUsageObservable");
        this.mPkgItems = new java.util.ArrayList();
        this.mCompItems = new java.util.ArrayList();
        this.lastComp = 0;
        this.lastPkg = 0;
        this.checkTask = new com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask(this, 0);
        if (p4.getApplicationContext() != null) {
            p4 = p4.getApplicationContext();
        }
        this.mContext = p4;
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask a(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        return p0.checkTask;
    }

    public static bridge synthetic java.util.List b(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        return p0.mCompItems;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread c(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        return p0.mHandler;
    }

    private void checkRunState(boolean p4)
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask v0_3 = new StringBuilder("checkRunState:");
        v0_3.append(p4);
        com.elvishew.xlog.XLog$Log.i("YkUsageObservable", v0_3.toString());
        this.mRunning = p4;
        if (p4 == null) {
            this.mHandler.removeCallbacks(this.checkTask);
            this.unRegisterReceiver();
            this.releaseCache();
        } else {
            this.registerReceiver();
            com.yunke.enterprise.service.common.scheduler.YkHandlerThread v4_3 = com.yunke.enterprise.service.common.manager.YkScreenManager.isScreenOn(this.mContext);
            com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask v0_4 = new StringBuilder("checkRunState:screenOn");
            v0_4.append(v4_3);
            com.elvishew.xlog.XLog$Log.i("YkUsageObservable", v0_4.toString());
            if (v4_3 != null) {
                this.checkTask.setState(1);
                this.mHandler.post(this.checkTask);
            }
        }
        return;
    }

    public static bridge synthetic java.util.List d(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        return p0.mPkgItems;
    }

    public static bridge synthetic boolean e(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        return p0.mRunning;
    }

    public static bridge synthetic void f(com.yunke.enterprise.service.common.usage.YkUsageObservable p0, boolean p1)
    {
        p0.checkRunState(p1);
        return;
    }

    public static bridge synthetic boolean g(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        return p0.isStart();
    }

    public static com.yunke.enterprise.service.common.usage.YkUsageObservable getInstance(android.content.Context p2)
    {
        if (com.yunke.enterprise.service.common.usage.YkUsageObservable.instance == null) {
            try {
                if (com.yunke.enterprise.service.common.usage.YkUsageObservable.instance == null) {
                    com.yunke.enterprise.service.common.usage.YkUsageObservable.instance = new com.yunke.enterprise.service.common.usage.YkUsageObservable(p2);
                }
            } catch (Throwable v2_2) {
                throw v2_2;
            }
        }
        return com.yunke.enterprise.service.common.usage.YkUsageObservable.instance;
    }

    public static bridge synthetic void h(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        p0.notifyEvent();
        return;
    }

    public static bridge synthetic void i(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        p0.notifyOnScreenOff();
        return;
    }

    private boolean isStart()
    {
        if ((this.mCompItems.isEmpty()) && (this.mPkgItems.isEmpty())) {
            int v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        return v0_4;
    }

    public static bridge synthetic void j(com.yunke.enterprise.service.common.usage.YkUsageObservable p0)
    {
        p0.releaseCache();
        return;
    }

    private void notifyComponentChanged(android.content.ComponentName p5)
    {
        int v0_2 = (p5.equals(this.lastComp) ^ 1);
        if (v0_2 != 0) {
            java.util.Iterator v1_4 = new StringBuilder("notifyComponentChanged---Last comp:");
            v1_4.append(this.lastComp);
            v1_4.append(",Current comp:");
            v1_4.append(p5);
            com.elvishew.xlog.XLog$Log.d("YkUsageObservable", v1_4.toString());
        }
        java.util.Iterator v1_2 = this.mCompItems.iterator();
        while (v1_2.hasNext()) {
            Throwable v2_4 = ((com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver) v1_2.next());
            if ((v2_4.isNextNotify()) || (v0_2 != 0)) {
                try {
                    v2_4.onChange(this.lastComp, p5);
                } catch (Throwable v2_5) {
                    v2_5.printStackTrace();
                }
            }
        }
        return;
    }

    private void notifyEvent()
    {
        try {
            com.yunke.enterprise.service.common.scheduler.YkHandlerThread v2_3 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopComp(this.mContext);
        } catch (com.yunke.enterprise.service.common.scheduler.YkHandlerThread v2_1) {
            this.mHandler.postDelayed(this.checkTask, 200);
            throw v2_1;
        }
        if (v2_3 != null) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask v3_5 = v2_3.getPackageName();
            if ((v3_5 != null) && (!this.mPkgItems.isEmpty())) {
                this.notifyPackageChanged(v3_5, this.lastPkg);
                this.lastPkg = v3_5;
            }
            if (!android.text.TextUtils.isEmpty(v2_3.getClassName())) {
                this.notifyComponentChanged(v2_3);
                this.lastComp = v2_3;
            }
            this.mHandler.postDelayed(this.checkTask, 200);
            return;
        } else {
            this.mHandler.postDelayed(this.checkTask, 200);
            return;
        }
    }

    private void notifyOnScreenOff()
    {
        com.elvishew.xlog.XLog$Log.i("YkUsageObservable", "notifyOnScreenOff");
        String v0_2 = this.lastComp;
        if ((v0_2 != null) || (this.lastPkg != null)) {
            String v0_1;
            if (v0_2 != null) {
                v0_1 = v0_2.getPackageName();
            } else {
                v0_1 = this.lastPkg;
            }
            this.notifyPackageChangedOnScreenOff(v0_1);
        }
        return;
    }

    private void notifyPackageChanged(String p6, String p7)
    {
        int v0_1 = (p6.equals(p7) ^ 1);
        java.util.Iterator v1_1 = this.mPkgItems.iterator();
        while (v1_1.hasNext()) {
            Throwable v2_1 = ((com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver) v1_1.next());
            if ((v2_1.isNextNotify()) || (v0_1 != 0)) {
                try {
                    v2_1.onChange(p7, p6);
                    String v3_2 = new StringBuilder();
                    v3_2.append("notifyPackageChanged---Last pkg:");
                    v3_2.append(p7);
                    v3_2.append(",Current pkg:");
                    v3_2.append(p6);
                    com.elvishew.xlog.XLog$Log.d("YkUsageObservable", v3_2.toString());
                } catch (Throwable v2_3) {
                    v2_3.printStackTrace();
                }
            }
        }
        return;
    }

    private void notifyPackageChangedOnScreenOff(String p3)
    {
        String v0_2 = this.mPkgItems.iterator();
        while (v0_2.hasNext()) {
            try {
                ((com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver) v0_2.next()).onScreenOffAppIntoBg(p3);
            } catch (Throwable v1_2) {
                v1_2.printStackTrace();
            }
        }
        String v0_4 = new StringBuilder("onScreenOffAppIntoBg---pkg:");
        v0_4.append(p3);
        com.elvishew.xlog.XLog$Log.i("YkUsageObservable", v0_4.toString());
        return;
    }

    private void registerReceiver()
    {
        if (this.receiver == null) {
            this.receiver = new com.yunke.enterprise.service.common.usage.YkUsageObservable$5(this);
            android.content.IntentFilter v0_4 = new android.content.IntentFilter();
            v0_4.addAction("android.intent.action.SCREEN_ON");
            v0_4.addAction("android.intent.action.SCREEN_OFF");
            com.yunke.enterprise.service.common.AppEnv.getContext().registerReceiver(this.receiver, v0_4);
            return;
        } else {
            return;
        }
    }

    private void releaseCache()
    {
        this.lastComp = 0;
        this.lastPkg = 0;
        return;
    }

    private void unRegisterReceiver()
    {
        if (this.receiver != null) {
            com.yunke.enterprise.service.common.AppEnv.getContext().unregisterReceiver(this.receiver);
            this.receiver = 0;
        }
        return;
    }

    public void register(com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver p3)
    {
        this.mHandler.post(new com.yunke.enterprise.service.common.usage.YkUsageObservable$2(this, p3));
        return;
    }

    public void register(com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver p3)
    {
        this.mHandler.post(new com.yunke.enterprise.service.common.usage.YkUsageObservable$1(this, p3));
        return;
    }

    public void unregister(com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver p3)
    {
        this.mHandler.post(new com.yunke.enterprise.service.common.usage.YkUsageObservable$4(this, p3));
        return;
    }

    public void unregister(com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver p3)
    {
        this.mHandler.post(new com.yunke.enterprise.service.common.usage.YkUsageObservable$3(this, p3));
        return;
    }
}
