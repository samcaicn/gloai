package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseAudioForStudioActivity$Companion {

    private ChooseAudioForStudioActivity$Companion()
    {
        return;
    }

    public synthetic ChooseAudioForStudioActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent chooseLocal(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity);
        v1_1.putExtra("type", 0);
        return v1_1;
    }

    public final android.content.Intent chooseRemote(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity);
        v1_1.putExtra("type", 1);
        return v1_1;
    }

    public final android.content.Intent chooseTTS(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity);
        v1_1.putExtra("type", 2);
        return v1_1;
    }
}
