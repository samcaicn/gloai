package com.yunke.home.ui.script.create;
public final class CreateRoomScriptFragment$Companion {

    private CreateRoomScriptFragment$Companion()
    {
        return;
    }

    public synthetic CreateRoomScriptFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.script.create.CreateRoomScriptFragment newInstance$default(com.yunke.home.ui.script.create.CreateRoomScriptFragment$Companion p0, Long p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.newInstance(p1);
    }

    public final com.yunke.home.ui.script.create.CreateRoomScriptFragment newInstance(Long p4)
    {
        this = new com.yunke.home.ui.script.create.CreateRoomScriptFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p4 != null) {
            v0_1.putLong("script_id", p4.longValue());
        }
        this.setArguments(v0_1);
        return this;
    }
}
