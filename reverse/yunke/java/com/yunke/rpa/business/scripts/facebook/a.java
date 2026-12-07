package com.yunke.rpa.business.scripts.facebook;
public final class a {
    public final String a;
    public final String b;

    public a(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final String a()
    {
        String v0_0 = this.a;
        String v2_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_0);
        v1_1.append(":");
        v1_1.append(v2_1);
        return v1_1.toString();
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.scripts.facebook.a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.rpa.business.scripts.facebook.a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.rpa.business.scripts.facebook.a) p5).b)) {
                        return 1;
                    } else {
                        return 0;
                    }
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

    public final int hashCode()
    {
        int v0_1;
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return (this.b.hashCode() + (v0_1 * 31));
    }

    public final String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("FacebookBarrageInfo(nickname=\'");
        v1_1.append(v0_0);
        v1_1.append("\', content=\'");
        v1_1.append(v3_1);
        v1_1.append("\')");
        return v1_1.toString();
    }
}
