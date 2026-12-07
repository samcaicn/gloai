package com.yunke.versioncontrol;
 class VersionApp$1 implements android.app.Application$ActivityLifecycleCallbacks {
    final synthetic com.yunke.versioncontrol.VersionApp this$0;

    public VersionApp$1(com.yunke.versioncontrol.VersionApp p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onActivityCreated(android.app.Activity p1, android.os.Bundle p2)
    {
        if ((p1 instanceof com.yunke.versioncontrol.MainActivity)) {
            com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.VersionApp.access$000(), "应用首次打开");
        }
        return;
    }

    public void onActivityDestroyed(android.app.Activity p1)
    {
        return;
    }

    public void onActivityPaused(android.app.Activity p1)
    {
        return;
    }

    public void onActivityResumed(android.app.Activity p1)
    {
        return;
    }

    public void onActivitySaveInstanceState(android.app.Activity p1, android.os.Bundle p2)
    {
        return;
    }

    public void onActivityStarted(android.app.Activity p3)
    {
        com.yunke.versioncontrol.VersionApp.access$108(this.this$0);
        if (com.yunke.versioncontrol.VersionApp.access$100(this.this$0) == 1) {
            com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.watchAsync(p3);
            if (com.yunke.versioncontrol.VersionApp.access$200(this.this$0)) {
                com.yunke.versioncontrol.VersionApp.access$202(this.this$0, 0);
                com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.VersionApp.access$000(), "应用回到前台");
                if ((p3 instanceof com.yunke.versioncontrol.MainActivity)) {
                    ((com.yunke.versioncontrol.MainActivity) p3).loadData();
                }
            }
        }
        return;
    }

    public void onActivityStopped(android.app.Activity p2)
    {
        com.yunke.versioncontrol.VersionApp.access$110(this.this$0);
        if ((com.yunke.versioncontrol.VersionApp.access$100(this.this$0) <= 0) && (!com.yunke.versioncontrol.VersionApp.access$200(this.this$0))) {
            com.yunke.versioncontrol.VersionApp.access$202(this.this$0, 1);
            com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.VersionApp.access$000(), "应用进入后台");
        }
        return;
    }
}
