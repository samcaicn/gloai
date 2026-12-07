package com.yunke.versioncontrol.periodic;
 class PeriodicWorkScheduler$1 implements java.lang.Runnable {
    final synthetic android.content.Context val$appContext;

    public PeriodicWorkScheduler$1(android.content.Context p1)
    {
        this.val$appContext = p1;
        return;
    }

    public void run()
    {
        try {
            com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.access$000(this.val$appContext);
            com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.access$100(this.val$appContext);
            return;
        } catch (Throwable v0_2) {
            B2.a.C(v0_2, new StringBuilder("watch error: "), com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.access$200());
            return;
        }
    }
}
