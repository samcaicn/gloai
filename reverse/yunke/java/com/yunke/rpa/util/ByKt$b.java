package com.yunke.rpa.util;
public final class ByKt$b implements o3.c {
    public final synthetic String a;
    public final synthetic String b;

    public ByKt$b(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "node");
        boolean v0_4 = p6.className();
        if (v0_4) {
            if (kotlin.text.StringsKt__StringsKt.K(v0_4, this.a, 0, 2, 0)) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p6.text(), this.b)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p6.desc(), this.b))) {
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
