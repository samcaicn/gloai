package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionTabFragment$Companion {

    private RemoteInteractionTabFragment$Companion()
    {
        return;
    }

    public synthetic RemoteInteractionTabFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment newInstance$default(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$Companion p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.newInstance(p1);
    }

    public final com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment newInstance(boolean p3)
    {
        this = new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("embedded", p3);
        this.setArguments(v0_1);
        return this;
    }
}
