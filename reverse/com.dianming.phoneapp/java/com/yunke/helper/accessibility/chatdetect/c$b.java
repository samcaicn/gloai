package com.yunke.helper.accessibility.chatdetect;
final class c$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.view.accessibility.AccessibilityNodeInfo a;

    c$b(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final CharSequence a(int p5)
    {
        String v1_0;
        String v5_2 = this.a.getChild(p5);
        Integer v0_1 = 0;
        if (v5_2 == null) {
            v1_0 = 0;
        } else {
            String v1_2 = v5_2.getClassName();
            if (v1_2 == null) {
            } else {
                String v1_3 = v1_2.toString();
                if (v1_3 == null) {
                } else {
                    v1_0 = kotlin.text.StringsKt.substringAfterLast$default(v1_3, 46, 0, 2, 0);
                }
            }
        }
        if (v5_2 != null) {
            v0_1 = Integer.valueOf(v5_2.getChildCount());
        }
        String v5_4 = new StringBuilder();
        v5_4.append(v1_0);
        v5_4.append("@");
        v5_4.append(v0_1);
        return v5_4.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((Number) p1).intValue());
    }
}
