package com.yunke.home.ui.pasterbank.add;
public final class ShowPasterBankActivity$Companion {

    private ShowPasterBankActivity$Companion()
    {
        return;
    }

    public synthetic ShowPasterBankActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent pickIntent(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity);
        v1_1.putExtra("pick_mode", 1);
        return v1_1;
    }

    public final void to(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1();
        v1_1.setClass(p2, com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity);
        p2.startActivity(v1_1);
        return;
    }
}
