package com.yunke.enterprise.service.common.usage;
public class AppForegroundMonitor implements android.os.Handler$Callback {
    private static final int ACTION_RETRY = 1;
    private static final int RETRY_COUNT = 3;
    private static final String TAG = "AppForegroundMonitor";
    private boolean executing;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread handler;
    private com.yunke.enterprise.service.common.usage.AppForegroundListener listener;
    private String mTarget;
    private com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor monitor;

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread -$$Nest$fgethandler(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p0)
    {
        return p0.handler;
    }

    static bridge synthetic String -$$Nest$fgetmTarget(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p0)
    {
        return p0.mTarget;
    }

    static bridge synthetic void -$$Nest$mhandleResult(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p0, boolean p1)
    {
        p0.handleResult(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mstopMonitor(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p0)
    {
        p0.stopMonitor();
        return;
    }

    public AppForegroundMonitor()
    {
        this.handler = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread(this, "AppForegroundMonitor");
        return;
    }

    private void handleResult(boolean p3)
    {
        this.handler.post(new com.yunke.enterprise.service.common.usage.AppForegroundMonitor$$ExternalSyntheticLambda0(this, p3));
        return;
    }

    private void performApp(int p4)
    {
        android.os.Message v0_2 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkg(com.yunke.enterprise.service.common.AppEnv.getContext());
        com.elvishew.xlog.XLog$Log.i("AppForegroundMonitor", new StringBuilder("perform app-count:").append(p4).append(", current top package: ").append(v0_2).append(", target package: ").append(this.mTarget).toString());
        if ((!android.text.TextUtils.equals(v0_2, this.mTarget)) || (p4 <= 1)) {
            android.os.Message v0_3;
            if (p4 <= 1) {
                v0_3 = 32768;
            } else {
                v0_3 = 0;
            }
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.startApp(this.mTarget, v0_3);
            android.os.Message v0_5 = new android.os.Message();
            v0_5.what = 1;
            v0_5.obj = Integer.valueOf(p4);
            this.handler.sendMessageDelayed(v0_5, 3000);
            this.startMonitor();
            return;
        } else {
            this.handleResult(1);
            return;
        }
    }

    private void retry(android.os.Message p2)
    {
        int v2_5 = ((Integer) p2.obj).intValue();
        this.stopMonitor();
        if (v2_5 < 3) {
            this.performApp((v2_5 + 1));
            return;
        } else {
            this.handleResult(0);
            com.elvishew.xlog.XLog$Log.i("AppForegroundMonitor", "show app failed");
            return;
        }
    }

    public static void startApp(String p1)
    {
        com.yunke.enterprise.service.common.usage.AppForegroundMonitor.startApp(p1, 32768);
        return;
    }

    public static void startApp(String p1, int p2)
    {
        com.yunke.enterprise.service.common.manager.YkAppManager.startApp(com.yunke.enterprise.service.common.AppEnv.getContext(), p1, (p2 | 268435456));
        return;
    }

    private void startMonitor()
    {
        if (this.monitor == null) {
            this.monitor = new com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor(this, 0);
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprise.service.common.AppEnv.getContext()).register(this.monitor);
        }
        return;
    }

    private void stopMonitor()
    {
        if (this.monitor != null) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprise.service.common.AppEnv.getContext()).unregister(this.monitor);
            this.monitor = 0;
        }
        return;
    }

    public boolean handleMessage(android.os.Message p3)
    {
        if (p3 != 0) {
            if (p3.what == 1) {
                this.retry(p3);
            }
            return 1;
        } else {
            return 0;
        }
    }

    synthetic void lambda$handleResult$0$com-yunke-enterprise-service-common-usage-AppForegroundMonitor(boolean p3)
    {
        if (this.executing) {
            com.yunke.enterprise.service.common.usage.AppForegroundListener v0_1 = this.listener;
            if (v0_1 != null) {
                this.executing = 0;
                if (!p3) {
                    v0_1.onFailed();
                } else {
                    v0_1.onSuccess();
                    return;
                }
            }
        }
        return;
    }

    public void setListener(String p2, com.yunke.enterprise.service.common.usage.AppForegroundListener p3)
    {
        if (!this.executing) {
            this.mTarget = p2;
            this.listener = p3;
            return;
        } else {
            com.elvishew.xlog.XLog$Log.d("AppForegroundMonitor", "current is executing");
            return;
        }
    }

    public void start()
    {
        if (!this.executing) {
            this.executing = 1;
            this.performApp(1);
            return;
        } else {
            com.elvishew.xlog.XLog$Log.d("AppForegroundMonitor", "current is executing");
            return;
        }
    }
}
