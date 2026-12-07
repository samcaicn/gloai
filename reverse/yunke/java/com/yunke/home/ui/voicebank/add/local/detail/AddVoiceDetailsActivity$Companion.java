package com.yunke.home.ui.voicebank.add.local.detail;
public final class AddVoiceDetailsActivity$Companion {

    private AddVoiceDetailsActivity$Companion()
    {
        return;
    }

    public synthetic AddVoiceDetailsActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent build$default(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsActivity$Companion p0, android.content.Context p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        return p0.build(p1, p2, p3);
    }

    public final android.content.Intent build(android.content.Context p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsActivity);
        v0_1.putExtra("title", p4);
        v0_1.putExtra("durationLimit", p5);
        return v0_1;
    }
}
