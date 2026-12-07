package com.yunke.home.ui.timbre;
public final class TrialListeningActivity$Companion {

    private TrialListeningActivity$Companion()
    {
        return;
    }

    public synthetic TrialListeningActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.api.home.model.SpeakInfo p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakInfo");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.timbre.TrialListeningActivity);
        v1_2.putExtra("extra_speak_info", p3);
        v1_2.putExtra("extra_is_my_timbre", p4);
        p2.startActivity(v1_2);
        return;
    }
}
