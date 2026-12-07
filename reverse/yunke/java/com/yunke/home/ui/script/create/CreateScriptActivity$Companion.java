package com.yunke.home.ui.script.create;
public final class CreateScriptActivity$Companion {

    private CreateScriptActivity$Companion()
    {
        return;
    }

    public synthetic CreateScriptActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent intentForResult(android.content.Context p3, com.yunke.home.model.response.GoodsBean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "goods");
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.home.ui.script.create.CreateScriptActivity);
        v0_1.putExtra("goods", p4);
        v0_1.putExtra("return_script_mode", 1);
        return v0_1;
    }

    public final android.content.Intent intentForResultContentOnly(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.script.create.CreateScriptActivity);
        v1_1.putExtra("return_content_only", 1);
        return v1_1;
    }
}
