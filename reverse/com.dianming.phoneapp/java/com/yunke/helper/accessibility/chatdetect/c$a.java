package com.yunke.helper.accessibility.chatdetect;
final class c$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.accessibility.chatdetect.c$a a;

    static c$a()
    {
        com.yunke.helper.accessibility.chatdetect.c$a.a = new com.yunke.helper.accessibility.chatdetect.c$a();
        return;
    }

    c$a()
    {
        super(1);
        return;
    }

    public final Boolean a(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        int v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        int v0_4 = p5.getClassName();
        if (v0_4 == 0) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.toString();
        }
        int v2_0 = 0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "android.widget.ImageView")) {
            boolean v5_1 = p5.getContentDescription();
            if ((v5_1) && (kotlin.text.StringsKt.contains$default(v5_1, "头像", 0, 2, 0) == 1)) {
                v2_0 = 1;
            }
        }
        return Boolean.valueOf(v2_0);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((android.view.accessibility.AccessibilityNodeInfo) p1));
    }
}
