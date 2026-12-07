package com.yunke.director;
public final class YKLiveDirectorApp$a implements android.app.Application$ActivityLifecycleCallbacks {
    public final synthetic com.yunke.director.YKLiveDirectorApp a;

    public YKLiveDirectorApp$a(com.yunke.director.YKLiveDirectorApp p1)
    {
        this.a = p1;
        return;
    }

    public void onActivityCreated(android.app.Activity p1, android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "activity");
        return;
    }

    public void onActivityDestroyed(android.app.Activity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "activity");
        return;
    }

    public void onActivityPaused(android.app.Activity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "activity");
        return;
    }

    public void onActivityResumed(android.app.Activity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "activity");
        return;
    }

    public void onActivitySaveInstanceState(android.app.Activity p1, android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "outState");
        return;
    }

    public void onActivityStarted(android.app.Activity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        com.yunke.director.YKLiveDirectorApp v3_1 = this.a;
        com.yunke.director.YKLiveDirectorApp.access$setStartedActivityCount$p(v3_1, (com.yunke.director.YKLiveDirectorApp.access$getStartedActivityCount$p(v3_1) + 1));
        if (com.yunke.director.YKLiveDirectorApp.access$getStartedActivityCount$p(this.a) == 1) {
            com.yunke.api.home.UserConfigSyncManager.a.r();
        }
        return;
    }

    public void onActivityStopped(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        com.yunke.director.YKLiveDirectorApp v1_1 = this.a;
        com.yunke.director.YKLiveDirectorApp.access$setStartedActivityCount$p(v1_1, (com.yunke.director.YKLiveDirectorApp.access$getStartedActivityCount$p(v1_1) - 1));
        return;
    }
}
