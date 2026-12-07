package com.yunke.home.ui.interactionbank.detail;
public final class ShowInteractionFragment$Companion {

    private ShowInteractionFragment$Companion()
    {
        return;
    }

    public synthetic ShowInteractionFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment build(int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "title");
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment v0_1 = new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("type", p4);
        v1_1.putString("title", p5);
        v0_1.setArguments(v1_1);
        return v0_1;
    }
}
