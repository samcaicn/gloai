package com.yunke.helper.accessibility.chatdetect;
final class c$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef a;
    final synthetic String b;
    final synthetic com.yunke.helper.accessibility.chatdetect.c c;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef d;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef e;

    c$c(kotlin.jvm.internal.Ref$ObjectRef p1, String p2, com.yunke.helper.accessibility.chatdetect.c p3, kotlin.jvm.internal.Ref$ObjectRef p4, kotlin.jvm.internal.Ref$ObjectRef p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(1);
        return;
    }

    public final Boolean a(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        if (this.a.element == null) {
            String v0_1;
            String v0_10 = p4.getClassName();
            Object v1_6 = 0;
            if (v0_10 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_10.toString();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "android.widget.TextView")) {
                if ((this.b == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getViewIdResourceName(), this.b))) {
                    String v0_7 = p4.getText();
                    if (v0_7 != null) {
                        String v0_8 = v0_7.toString();
                        if (v0_8 != null) {
                            if ((v0_8.length() != 0) && (!com.yunke.helper.accessibility.chatdetect.c.b(this.c).matches(v0_8))) {
                                if (p4.isLongClickable()) {
                                    Boolean v4_2 = this.d;
                                    if (v4_2.element == null) {
                                        v4_2.element = v0_8;
                                    }
                                }
                                Boolean v4_3 = this.e;
                                if (v4_3.element == null) {
                                    v4_3.element = v0_8;
                                }
                                return Boolean.TRUE;
                            } else {
                                return Boolean.TRUE;
                            }
                        }
                    }
                    return Boolean.TRUE;
                } else {
                    Boolean v4_7 = p4.getText();
                    if (v4_7 != null) {
                        v1_6 = v4_7.toString();
                    }
                    if ((v1_6 == null) || ((kotlin.text.StringsKt.isBlank(v1_6)) || (com.yunke.helper.accessibility.chatdetect.c.b(this.c).matches(v1_6)))) {
                        return Boolean.TRUE;
                    } else {
                        this.a.element = v1_6;
                        return Boolean.FALSE;
                    }
                }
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
