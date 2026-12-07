package com.yunke.home.ui.timbre;
public final class RecordSoundActivity$Companion {

    private RecordSoundActivity$Companion()
    {
        return;
    }

    public synthetic RecordSoundActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void start$default(com.yunke.home.ui.timbre.RecordSoundActivity$Companion p0, android.content.Context p1, com.yunke.api.home.model.SpeakInfo p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.start(p1, p2);
        return;
    }

    public final void start(android.content.Context p3, com.yunke.api.home.model.SpeakInfo p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        android.content.Intent v2_1 = new android.content.Intent;
        v2_1(p3, com.yunke.home.ui.timbre.RecordSoundActivity);
        if (p4 != null) {
            v2_1.putExtra("extra_speak_info_id", p4.getSpeakId());
            v2_1.putExtra("extra_speak_info_name", p4.getName());
        }
        p3.startActivity(v2_1);
        return;
    }

    public final void start(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.timbre.RecordSoundActivity);
        v1_1.putExtra("extra_speak_info_id", p3);
        v1_1.putExtra("extra_speak_info_name", p4);
        p2.startActivity(v1_1);
        return;
    }
}
