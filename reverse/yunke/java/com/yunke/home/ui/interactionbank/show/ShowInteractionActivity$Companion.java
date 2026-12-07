package com.yunke.home.ui.interactionbank.show;
public final class ShowInteractionActivity$Companion {

    private ShowInteractionActivity$Companion()
    {
        return;
    }

    public synthetic ShowInteractionActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void to(android.content.Context p2, com.yunke.api.live.model.InteractionAction p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "interactionAction");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2();
        v1_2.setClass(p2, com.yunke.home.ui.interactionbank.show.ShowInteractionActivity);
        v1_2.putExtra("DATA", p3);
        p2.startActivity(v1_2);
        return;
    }
}
