package com.yunke.home.ui.remotescript.create;
public final class LiveScriptGenerateFragment$Companion {

    private LiveScriptGenerateFragment$Companion()
    {
        return;
    }

    public synthetic LiveScriptGenerateFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment newInstance$default(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$Companion p0, String p1, Long p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.newInstance(p1, p2, p3);
    }

    public final com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment newInstance(String p3, Long p4, Integer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prompt");
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment v0_1 = new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("prompt", p3);
        if (p4 != null) {
            v1_1.putLong("goods_id", p4.longValue());
        }
        if (p5 != null) {
            v1_1.putInt("category_id", p5.intValue());
        }
        v0_1.setArguments(v1_1);
        return v0_1;
    }
}
