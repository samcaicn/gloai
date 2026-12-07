package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudPickFragment$Companion {

    private LiveScriptCloudPickFragment$Companion()
    {
        return;
    }

    public synthetic LiveScriptCloudPickFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment newInstance(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomId");
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment v2_1 = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("room_id", p3);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
