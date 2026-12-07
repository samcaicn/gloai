package com.yunke.home.ui.liveStream.checker;
public final class TimerLiveCheckerActivity$Companion {

    private TimerLiveCheckerActivity$Companion()
    {
        return;
    }

    public synthetic TimerLiveCheckerActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        com.yunke.base.utils.WorkPhonePermissionsUtil.a.b();
        android.content.Intent v1_3 = new android.content.Intent;
        v1_3(p2, com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity);
        v1_3.addFlags(268435456);
        v1_3.addFlags(67108864);
        v1_3.putExtra("live_info", p3);
        p2.startActivity(v1_3);
        return;
    }
}
