package com.yunke.api.live;
public final class YKLiveAppContext {
    public static final com.yunke.api.live.YKLiveAppContext$Companion Companion;
    public static final com.yunke.api.live.YKLiveAppContext b;
    public android.app.Application a;

    static YKLiveAppContext()
    {
        com.yunke.api.live.YKLiveAppContext.Companion = new com.yunke.api.live.YKLiveAppContext$Companion(0);
        com.yunke.api.live.YKLiveAppContext.b = com.yunke.api.live.YKLiveAppContext$a.a.a();
        return;
    }

    private YKLiveAppContext()
    {
        return;
    }

    public synthetic YKLiveAppContext(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic android.app.Application a(com.yunke.api.live.YKLiveAppContext p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.api.live.YKLiveAppContext b()
    {
        return com.yunke.api.live.YKLiveAppContext.b;
    }

    public final void c(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        this.a = p2;
        this.d();
        androidx.work.WorkManager.getInstance(p2);
        com.yunke.api.live.CameraStateManager.a.g(p2);
        return;
    }

    public final void d()
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.live.service");
        String v1_2 = this.a;
        android.app.Application v2 = 0;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("application");
            v1_2 = 0;
        }
        v0_1.setPackage(v1_2.getPackageName());
        com.yunke.base.YKAppContext v4_1 = this.a;
        if (v4_1 != null) {
            v2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("application");
        }
        v2.startForegroundService(v0_1);
        com.yunke.base.YKAppContext.Companion.getContext().startMainProcess();
        return;
    }
}
