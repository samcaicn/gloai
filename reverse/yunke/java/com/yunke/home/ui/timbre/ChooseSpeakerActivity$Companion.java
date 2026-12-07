package com.yunke.home.ui.timbre;
public final class ChooseSpeakerActivity$Companion {

    private ChooseSpeakerActivity$Companion()
    {
        return;
    }

    public synthetic ChooseSpeakerActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent createResultIntent(com.yunke.api.home.model.SpeakInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakInfo");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1();
        v1_1.putExtra("speak_info", p2);
        return v1_1;
    }
}
