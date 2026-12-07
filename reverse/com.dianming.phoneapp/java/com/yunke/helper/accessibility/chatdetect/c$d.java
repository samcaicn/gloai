package com.yunke.helper.accessibility.chatdetect;
final class c$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef a;

    c$d(kotlin.jvm.internal.Ref$ObjectRef p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(android.view.accessibility.AccessibilityNodeInfo p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "node");
        if (this.a.element == null) {
            kotlin.jvm.internal.Ref$ObjectRef v0_1;
            kotlin.jvm.internal.Ref$ObjectRef v0_7 = p6.getClassName();
            if (v0_7 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_7.toString();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "androidx.recyclerview.widget.RecyclerView")) {
                kotlin.jvm.internal.Ref$ObjectRef v0_3 = p6.getChildCount();
                int v2_1 = 0;
                while (v2_1 < v0_3) {
                    boolean v3_0 = p6.getChild(v2_1);
                    if (v3_0) {
                        boolean v3_2;
                        boolean v3_1 = v3_0.getClassName();
                        if (!v3_1) {
                            v3_2 = 0;
                        } else {
                            v3_2 = v3_1.toString();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2, "android.widget.RelativeLayout")) {
                            this.a.element = p6;
                            break;
                        }
                    }
                    v2_1++;
                }
                return Boolean.TRUE;
            } else {
                return Boolean.TRUE;
            }
        } else {
            return Boolean.FALSE;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((android.view.accessibility.AccessibilityNodeInfo) p1));
    }
}
