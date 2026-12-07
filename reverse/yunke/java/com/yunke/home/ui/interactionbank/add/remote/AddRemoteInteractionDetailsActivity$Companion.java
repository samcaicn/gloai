package com.yunke.home.ui.interactionbank.add.remote;
public final class AddRemoteInteractionDetailsActivity$Companion {

    private AddRemoteInteractionDetailsActivity$Companion()
    {
        return;
    }

    public synthetic AddRemoteInteractionDetailsActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent addRemoteInteraction$default(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity$Companion p0, android.content.Context p1, com.yunke.home.model.vo.GroupVO p2, com.yunke.api.live.model.InteractionAction p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.addRemoteInteraction(p1, p2, p3);
    }

    public final android.content.Intent addRemoteInteraction(android.content.Context p2, com.yunke.home.model.vo.GroupVO p3, com.yunke.api.live.model.InteractionAction p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupVO");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity);
        v1_2.putExtra("DATA", p4);
        v1_2.putExtra("group_vo", p3);
        return v1_2;
    }
}
