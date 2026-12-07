package com.yunke.lib_common.util;
public final class ForegroundActivityTracker {
    public static final com.yunke.lib_common.util.ForegroundActivityTracker INSTANCE;
    private static volatile ref.WeakReference current;
    private static volatile boolean installed;

    static ForegroundActivityTracker()
    {
        com.yunke.lib_common.util.ForegroundActivityTracker.INSTANCE = new com.yunke.lib_common.util.ForegroundActivityTracker();
        return;
    }

    private ForegroundActivityTracker()
    {
        return;
    }

    public static final synthetic ref.WeakReference access$getCurrent$p()
    {
        return com.yunke.lib_common.util.ForegroundActivityTracker.current;
    }

    public static final synthetic void access$setCurrent$p(ref.WeakReference p0)
    {
        com.yunke.lib_common.util.ForegroundActivityTracker.current = p0;
        return;
    }

    public final android.app.Activity current()
    {
        android.app.Activity v2_0 = com.yunke.lib_common.util.ForegroundActivityTracker.current;
        if (v2_0 != null) {
            android.app.Activity v2_2 = ((android.app.Activity) v2_0.get());
            if ((v2_2 != null) && ((!v2_2.isFinishing()) && (!v2_2.isDestroyed()))) {
                return v2_2;
            }
        }
        return 0;
    }

    public final void install(android.app.Application p1)
    {
        p1.getClass();
        if (!com.yunke.lib_common.util.ForegroundActivityTracker.installed) {
            com.yunke.lib_common.util.ForegroundActivityTracker.installed = 1;
            com.yunke.lib_common.util.ForegroundActivityTracker$install$1 v0_2 = new com.yunke.lib_common.util.ForegroundActivityTracker$install$1;
            v0_2();
            p1.registerActivityLifecycleCallbacks(v0_2);
            return;
        } else {
            return;
        }
    }

    public final boolean isForeground()
    {
        if (this.current() == null) {
            return 0;
        } else {
            return 1;
        }
    }
}
