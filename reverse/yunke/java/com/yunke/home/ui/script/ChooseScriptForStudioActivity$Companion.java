package com.yunke.home.ui.script;
public final class ChooseScriptForStudioActivity$Companion {

    private ChooseScriptForStudioActivity$Companion()
    {
        return;
    }

    public synthetic ChooseScriptForStudioActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent createIntent$default(com.yunke.home.ui.script.ChooseScriptForStudioActivity$Companion p0, android.content.Context p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.createIntent(p1, p2);
    }

    public static synthetic void start$default(com.yunke.home.ui.script.ChooseScriptForStudioActivity$Companion p0, android.content.Context p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.start(p1, p2);
        return;
    }

    public final android.content.Intent createIntent(android.content.Context p5, Long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        android.content.Intent v4_1 = new android.content.Intent;
        v4_1(p5, com.yunke.home.ui.script.ChooseScriptForStudioActivity);
        if (p6 != 0) {
            if (p6.longValue() < 0) {
                p6 = 0;
            }
            if (p6 != 0) {
                v4_1.putExtra("selected_script_id", p6.longValue());
            }
        }
        return v4_1;
    }

    public final void start(android.content.Context p2, Long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        p2.startActivity(this.createIntent(p2, p3));
        return;
    }
}
