package com.yunke.enterprise.service.common.backup;
public class BackupPackageMonitor extends com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver {
    private static final String TAG = "BackupTaskQueue2:BackupPackageMonitor";
    private final com.yunke.enterprise.service.common.backup.BackupPackageMonitor$Callback callback;
    private final android.content.Context context;
    private final java.util.concurrent.atomic.AtomicBoolean sStarted;
    private String targetPackageName;

    public BackupPackageMonitor(android.content.Context p2, com.yunke.enterprise.service.common.backup.BackupPackageMonitor$Callback p3)
    {
        this.sStarted = new java.util.concurrent.atomic.AtomicBoolean();
        this.context = p2;
        this.callback = p3;
        return;
    }

    public void callbackToLeave()
    {
        this.stop();
        this.callback.onLeave();
        return;
    }

    public boolean isRunning()
    {
        return this.sStarted.get();
    }

    public void onChange(String p1, String p2)
    {
        super.onChange(p1, p2);
        if (this.isRunning()) {
            if (!android.text.TextUtils.equals(p2, this.targetPackageName)) {
                this.callbackToLeave();
                return;
            } else {
                this.callback.onEnter();
                return;
            }
        } else {
            return;
        }
    }

    public void onScreenOffAppIntoBg(String p2)
    {
        super.onScreenOffAppIntoBg(p2);
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2:BackupPackageMonitor", "onScreenOffAppIntoBg");
        if (this.isRunning()) {
            this.callbackToLeave();
        }
        return;
    }

    public void start(String p3)
    {
        if (com.yunke.enterprise.service.common.manager.YkScreenManager.isScreenOn(this.context)) {
            int v0_7 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkg(this.context);
            if ((!android.text.TextUtils.isEmpty(v0_7)) && (android.text.TextUtils.equals(p3, v0_7))) {
                if (!this.sStarted.get()) {
                    this.targetPackageName = p3;
                    this.sStarted.set(1);
                    com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(this.context).register(this);
                    return;
                } else {
                    return;
                }
            } else {
                this.callbackToLeave();
                return;
            }
        } else {
            this.callbackToLeave();
            return;
        }
    }

    public void stop()
    {
        if (this.isRunning()) {
            this.sStarted.set(0);
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(this.context).unregister(this);
            return;
        } else {
            return;
        }
    }
}
