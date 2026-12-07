package com.yunke.home.ui.remotescript;
public final class RoomLiveScriptActivity$Companion {

    private RoomLiveScriptActivity$Companion()
    {
        return;
    }

    public synthetic RoomLiveScriptActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent createIntent(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomId");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.remotescript.RoomLiveScriptActivity);
        v1_2.putExtra("room_id", p3);
        return v1_2;
    }
}
