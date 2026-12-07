package com.yunke.rpa.util;
public final class By$a implements o3.c {
    public final synthetic String a;

    public By$a(String p1)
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
                boolean v0_2 = p4.text();
                String v4_1 = p4.desc();
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, this.a)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, this.a))) {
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
