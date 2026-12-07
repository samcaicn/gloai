package com.yunke.home.data;
public final class b$a extends com.yunke.home.data.b {
    public final String a;
    public final String b;

    public b$a(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "delta");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "accumulated");
        super(0);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final String a()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.data.b$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.data.b$a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.data.b$a) p5).b)) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Content(delta=");
        v1_1.append(v0_0);
        v1_1.append(", accumulated=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
