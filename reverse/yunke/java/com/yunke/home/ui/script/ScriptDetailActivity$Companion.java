package com.yunke.home.ui.script;
public final class ScriptDetailActivity$Companion {

    private ScriptDetailActivity$Companion()
    {
        return;
    }

    public synthetic ScriptDetailActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent intentForEdit(android.content.Context p2, long p3, long p5, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "content");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.script.ScriptDetailActivity);
        v1_2.putExtra("script_id", p3);
        v1_2.putExtra("goods_id", p5);
        v1_2.putExtra("script_content", p7);
        return v1_2;
    }
}
