package com.yunke.home.ui.script;
public final class ManualInputScriptActivity$Companion {

    private ManualInputScriptActivity$Companion()
    {
        return;
    }

    public synthetic ManualInputScriptActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent newIntent(android.content.Context p3, com.yunke.home.model.response.GoodsBean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "goods");
        android.content.Intent v2_2 = new android.content.Intent;
        v2_2(p3, com.yunke.home.ui.script.ManualInputScriptActivity);
        v2_2.putExtra("goods_id", p4.getId());
        return v2_2;
    }
}
