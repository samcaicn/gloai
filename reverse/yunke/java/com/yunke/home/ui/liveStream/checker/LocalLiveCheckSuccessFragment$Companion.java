package com.yunke.home.ui.liveStream.checker;
public final class LocalLiveCheckSuccessFragment$Companion {

    private LocalLiveCheckSuccessFragment$Companion()
    {
        return;
    }

    public synthetic LocalLiveCheckSuccessFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment build(com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment v2_1 = new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelable("live_info", p3);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
