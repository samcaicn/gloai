package com.yunke.helper.accessibility.screenstate;
public final class ScreenStateDelegate$Companion {

    private ScreenStateDelegate$Companion()
    {
        return;
    }

    public synthetic ScreenStateDelegate$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final kotlinx.coroutines.flow.SharedFlow a()
    {
        return com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.c();
    }

    public final void b(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        androidx.core.content.ContextCompat.registerReceiver(p4, new com.yunke.helper.accessibility.screenstate.ScreenStateDelegate$Companion$registerScreenOffReceiver$receiver$1(), new android.content.IntentFilter("android.intent.action.SCREEN_OFF"), 4);
        return;
    }
}
