package com.yunke.home.ui.script.create;
public final class ScriptGenerateActivity$Companion {

    private ScriptGenerateActivity$Companion()
    {
        return;
    }

    public synthetic ScriptGenerateActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent intentForReturn(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        android.content.Intent v1_3 = new android.content.Intent;
        v1_3(p2, com.yunke.home.ui.script.create.ScriptGenerateActivity);
        v1_3.putExtra("script_prompt", p3);
        v1_3.putExtra("script_model", p4);
        v1_3.putExtra("return_script", 1);
        return v1_3;
    }

    public final void start(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        android.content.Intent v1_3 = new android.content.Intent;
        v1_3(p2, com.yunke.home.ui.script.create.ScriptGenerateActivity);
        v1_3.putExtra("script_prompt", p3);
        v1_3.putExtra("script_model", p4);
        p2.startActivity(v1_3);
        return;
    }
}
