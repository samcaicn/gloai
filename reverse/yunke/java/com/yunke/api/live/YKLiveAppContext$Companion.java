package com.yunke.api.live;
public final class YKLiveAppContext$Companion {

    private YKLiveAppContext$Companion()
    {
        return;
    }

    public synthetic YKLiveAppContext$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.app.Application getContext()
    {
        int v0_2 = com.yunke.api.live.YKLiveAppContext.a(this.getInstance());
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("application");
            v0_2 = 0;
        }
        return v0_2;
    }

    public final com.yunke.api.live.YKLiveAppContext getInstance()
    {
        return com.yunke.api.live.YKLiveAppContext.b();
    }
}
