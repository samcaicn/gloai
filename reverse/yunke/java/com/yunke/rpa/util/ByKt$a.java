package com.yunke.rpa.util;
public final class ByKt$a implements o3.c {
    public final synthetic String a;

    public ByKt$a(String p1)
    {
        this.a = p1;
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "node");
        boolean v0_4 = p4.className();
        if (v0_4) {
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "android.widget.Button")) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "android.widget.TextView"))) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.text(), this.a)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p4.desc(), this.a))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
