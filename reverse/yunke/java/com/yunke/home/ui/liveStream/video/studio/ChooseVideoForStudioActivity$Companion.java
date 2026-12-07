package com.yunke.home.ui.liveStream.video.studio;
public final class ChooseVideoForStudioActivity$Companion {

    private ChooseVideoForStudioActivity$Companion()
    {
        return;
    }

    public synthetic ChooseVideoForStudioActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent chooseLocalVideo$default(com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity$Companion p0, android.content.Context p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.chooseLocalVideo(p1, p2);
    }

    public static synthetic android.content.Intent chooseRemoteVideo$default(com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity$Companion p0, android.content.Context p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.chooseRemoteVideo(p1, p2);
    }

    public final android.content.Intent chooseLocalVideo(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity);
        v1_1.putExtra("is_local", 1);
        v1_1.putExtra("component_id", p3);
        return v1_1;
    }

    public final android.content.Intent chooseRemoteVideo(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity);
        v1_1.putExtra("is_local", 0);
        v1_1.putExtra("component_id", p3);
        return v1_1;
    }
}
