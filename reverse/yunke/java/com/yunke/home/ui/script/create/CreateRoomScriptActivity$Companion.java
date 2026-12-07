package com.yunke.home.ui.script.create;
public final class CreateRoomScriptActivity$Companion {

    private CreateRoomScriptActivity$Companion()
    {
        return;
    }

    public synthetic CreateRoomScriptActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void startForEdit(android.content.Context p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.script.create.CreateRoomScriptActivity);
        v1_1.putExtra("script_id", p3);
        p2.startActivity(v1_1);
        return;
    }

    public final void startForResult(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.script.create.CreateRoomScriptActivity);
        p2.startActivity(v1_1);
        return;
    }
}
