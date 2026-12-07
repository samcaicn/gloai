package com.yunke.lib_common.util;
public final class ForegroundActivityTracker$install$1 implements android.app.Application$ActivityLifecycleCallbacks {

    public ForegroundActivityTracker$install$1()
    {
        return;
    }

    public void onActivityCreated(android.app.Activity p1, android.os.Bundle p2)
    {
        p1.getClass();
        return;
    }

    public void onActivityDestroyed(android.app.Activity p1)
    {
        p1.getClass();
        return;
    }

    public void onActivityPaused(android.app.Activity p2)
    {
        int v1_1;
        p2.getClass();
        int v1_0 = com.yunke.lib_common.util.ForegroundActivityTracker.access$getCurrent$p();
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = ((android.app.Activity) v1_0.get());
        }
        if (v1_1 == p2) {
            com.yunke.lib_common.util.ForegroundActivityTracker.access$setCurrent$p(0);
        }
        return;
    }

    public void onActivityResumed(android.app.Activity p1)
    {
        p1.getClass();
        this = new ref.WeakReference;
        super(p1);
        com.yunke.lib_common.util.ForegroundActivityTracker.access$setCurrent$p(super);
        return;
    }

    public void onActivitySaveInstanceState(android.app.Activity p1, android.os.Bundle p2)
    {
        p1.getClass();
        p2.getClass();
        return;
    }

    public void onActivityStarted(android.app.Activity p1)
    {
        p1.getClass();
        return;
    }

    public void onActivityStopped(android.app.Activity p1)
    {
        p1.getClass();
        return;
    }
}
