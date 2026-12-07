package com.yunke.home.ui.interactionbank;
public final class InteractionActivity$Companion {

    private InteractionActivity$Companion()
    {
        return;
    }

    public synthetic InteractionActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent buildIntent$default(com.yunke.home.ui.interactionbank.InteractionActivity$Companion p0, android.content.Context p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.buildIntent(p1, p2, p3);
    }

    public static synthetic void to$default(com.yunke.home.ui.interactionbank.InteractionActivity$Companion p0, android.content.Context p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.to(p1, p2);
        return;
    }

    public final android.content.Intent buildIntent(android.content.Context p1, boolean p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        android.content.Intent v0_1 = new android.content.Intent;
        v0_1(p1, com.yunke.home.ui.interactionbank.InteractionActivity);
        return v0_1;
    }

    public final void to(android.content.Context p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        android.content.Intent v0_1 = new android.content.Intent;
        v0_1(p1, com.yunke.home.ui.interactionbank.InteractionActivity);
        p1.startActivity(v0_1);
        return;
    }
}
