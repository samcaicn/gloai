package com.yunke.live;
public final class YKFGService$Companion {

    private YKFGService$Companion()
    {
        return;
    }

    public synthetic YKFGService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.live.YKFGService);
        p2.startForegroundService(v1_1);
        return;
    }
}
