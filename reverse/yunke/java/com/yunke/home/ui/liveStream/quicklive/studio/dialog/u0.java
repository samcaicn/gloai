package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class u0 {
    public final String a;

    public u0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "path");
        this.a = p2;
        return;
    }

    public final String a()
    {
        return kotlin.text.StringsKt__StringsKt.M0(this.a, "/", this.a);
    }

    public final String b()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0) p4).a)) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.a;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ImagePathItem(path=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
