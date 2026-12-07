package com.yunke.home.ui.remotescript.detail;
public final class LiveScriptDetailFragment$Companion {

    private LiveScriptDetailFragment$Companion()
    {
        return;
    }

    public synthetic LiveScriptDetailFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment newInstance(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomId");
        com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment v2_1 = new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("room_id", p3);
        v0_1.putInt("script_id", p4);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
